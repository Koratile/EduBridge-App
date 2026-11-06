package intranet.newtonhouse.data.repository

import android.util.Log
import intranet.newtonhouse.data.remote.TranslateRequestText
import intranet.newtonhouse.data.remote.TranslatorApi
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// Where finished translations are kept. OfflineCache implements this, so they are wiped on logout.
interface TranslationStore {
    fun loadTranslation(language: String, text: String): String?
    fun saveTranslations(language: String, translations: Map<String, String>)
}

/**
 * Translates text written by school staff. It never throws: if there is no key, no connection
 * or the service fails, the caller gets the original text back so the screen still has content.
 *
 * Each piece of text on a screen asks separately, so requests made close together are collected
 * into one call. The service bills per character, so a text is only ever sent once.
 */
class TranslationRepo(
    private val api: TranslatorApi,
    private val store: TranslationStore,
    private val isConfigured: Boolean
) {
    private data class Request(val language: String, val text: String)

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val lock = Any()
    private val waiting = LinkedHashMap<Request, CompletableDeferred<String>>()
    private val sending = HashMap<Request, CompletableDeferred<String>>()
    private var sendIsScheduled = false

    @Volatile
    private var pausedUntilMillis = 0L

    fun cached(text: String, language: String): String? = store.loadTranslation(language, text)

    suspend fun translate(text: String, language: String): String {
        cached(text, language)?.let { return it }

        if (!isConfigured || System.currentTimeMillis() < pausedUntilMillis) {
            return text
        }

        val request = Request(language, text)
        val result = synchronized(lock) {
            sending[request] ?: waiting.getOrPut(request) { CompletableDeferred() }.also {
                scheduleSend()
            }
        }
        return result.await()
    }

    // Must be called while holding the lock.
    private fun scheduleSend() {
        if (sendIsScheduled) {
            return
        }
        sendIsScheduled = true
        scope.launch {
            delay(COLLECT_WINDOW_MILLIS)
            sendWaitingRequests()
        }
    }

    private suspend fun sendWaitingRequests() {
        val requests = synchronized(lock) {
            sendIsScheduled = false
            val taken = waiting.keys.toList()
            sending.putAll(waiting)
            waiting.clear()
            taken
        }

        for ((language, sameLanguage) in requests.groupBy { it.language }) {
            for (batch in splitIntoBatches(sameLanguage) { it.text.length }) {
                send(language, batch)
            }
        }
    }

    private suspend fun send(language: String, batch: List<Request>) {
        val translations = HashMap<String, String>()
        try {
            if (System.currentTimeMillis() >= pausedUntilMillis) {
                val results = api.translate(language, batch.map { TranslateRequestText(it.text) })
                check(results.size == batch.size) { "Expected ${batch.size} results, got ${results.size}" }
                for (index in batch.indices) {
                    val translated = results[index].translations.firstOrNull()?.text
                    if (translated != null) {
                        translations[batch[index].text] = translated
                    }
                }
                store.saveTranslations(language, translations)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            pausedUntilMillis = System.currentTimeMillis() + PAUSE_AFTER_FAILURE_MILLIS
            // Only the type is logged, because the message could include school content.
            Log.w(TAG, "Translation failed: ${e.javaClass.simpleName}")
        } finally {
            synchronized(lock) {
                for (request in batch) {
                    sending.remove(request)?.complete(translations[request.text] ?: request.text)
                }
            }
        }
    }

    companion object {
        private const val TAG = "TranslationRepo"
        private const val COLLECT_WINDOW_MILLIS = 60L
        private const val PAUSE_AFTER_FAILURE_MILLIS = 60_000L

        // Azure allows 1,000 texts and 50,000 characters per request. Staying below that
        // leaves room for the characters the JSON adds.
        const val MAX_TEXTS_PER_REQUEST = 100
        const val MAX_CHARACTERS_PER_REQUEST = 40_000

        fun <T> splitIntoBatches(items: List<T>, lengthOf: (T) -> Int): List<List<T>> {
            val batches = mutableListOf<List<T>>()
            var current = mutableListOf<T>()
            var currentLength = 0

            for (item in items) {
                val length = lengthOf(item)
                val isFull = current.size == MAX_TEXTS_PER_REQUEST ||
                        currentLength + length > MAX_CHARACTERS_PER_REQUEST
                if (current.isNotEmpty() && isFull) {
                    batches.add(current)
                    current = mutableListOf()
                    currentLength = 0
                }
                current.add(item)
                currentLength += length
            }
            if (current.isNotEmpty()) {
                batches.add(current)
            }
            return batches
        }
    }
}
