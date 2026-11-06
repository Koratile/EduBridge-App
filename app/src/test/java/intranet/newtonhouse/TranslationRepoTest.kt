package intranet.newtonhouse

import intranet.newtonhouse.data.remote.TranslateRequestText
import intranet.newtonhouse.data.remote.TranslateResult
import intranet.newtonhouse.data.remote.TranslatedText
import intranet.newtonhouse.data.remote.TranslatorApi
import intranet.newtonhouse.data.repository.TranslationRepo
import intranet.newtonhouse.data.repository.TranslationStore
import intranet.newtonhouse.di.TranslationModule
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.runBlocking
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException

class TranslationRepoTest {

    private class MemoryStore : TranslationStore {
        val saved = HashMap<String, String>()

        override fun loadTranslation(language: String, text: String) = saved["$language|$text"]

        override fun saveTranslations(language: String, translations: Map<String, String>) {
            for ((text, translation) in translations) {
                saved["$language|$text"] = translation
            }
        }
    }

    private class FakeApi(private val failure: Exception? = null) : TranslatorApi {
        val calls = mutableListOf<List<String>>()

        override suspend fun translate(
            targetLanguage: String,
            texts: List<TranslateRequestText>
        ): List<TranslateResult> {
            synchronized(calls) { calls.add(texts.map { it.text }) }
            failure?.let { throw it }
            return texts.map {
                TranslateResult(listOf(TranslatedText("$targetLanguage:${it.text}", targetLanguage)))
            }
        }
    }

    @Test
    fun textsRequestedTogether_shareOneCall_andEachGetsItsOwnResult() = runBlocking {
        val api = FakeApi()
        val repo = TranslationRepo(api, MemoryStore(), isConfigured = true)

        val results = listOf("Sports day", "Parents evening", "Sports day")
            .map { async { repo.translate(it, "zu") } }
            .awaitAll()

        assertEquals(listOf("zu:Sports day", "zu:Parents evening", "zu:Sports day"), results)
        assertEquals(1, api.calls.size)
        assertEquals(listOf("Sports day", "Parents evening"), api.calls[0])
    }

    @Test
    fun translatedText_isNotPaidForTwice() = runBlocking {
        val api = FakeApi()
        val repo = TranslationRepo(api, MemoryStore(), isConfigured = true)

        repo.translate("Sports day", "af")
        assertEquals("af:Sports day", repo.cached("Sports day", "af"))
        assertEquals("af:Sports day", repo.translate("Sports day", "af"))

        assertEquals(1, api.calls.size)
    }

    @Test
    fun translations_areKeptPerLanguage() = runBlocking {
        val repo = TranslationRepo(FakeApi(), MemoryStore(), isConfigured = true)

        assertEquals("af:Sports day", repo.translate("Sports day", "af"))
        assertEquals("zu:Sports day", repo.translate("Sports day", "zu"))
    }

    @Test
    fun withoutAKey_originalIsShownAndNothingIsSent() = runBlocking {
        val api = FakeApi()
        val repo = TranslationRepo(api, MemoryStore(), isConfigured = false)

        assertEquals("Sports day", repo.translate("Sports day", "zu"))
        assertTrue(api.calls.isEmpty())
    }

    @Test
    fun whenTheServiceFails_originalIsShown_notCached_andCallsPause() = runBlocking {
        val api = FakeApi(failure = IOException("offline"))
        val repo = TranslationRepo(api, MemoryStore(), isConfigured = true)

        assertEquals("Sports day", repo.translate("Sports day", "zu"))
        assertNull(repo.cached("Sports day", "zu"))

        assertEquals("Parents evening", repo.translate("Parents evening", "zu"))
        assertEquals(1, api.calls.size)
    }

    @Test
    fun batches_stayWithinAzureLimits() {
        val manyTexts = List(250) { "x" }
        assertEquals(
            listOf(100, 100, 50),
            TranslationRepo.splitIntoBatches(manyTexts) { it.length }.map { it.size }
        )

        val longTexts = List(3) { "x".repeat(25_000) }
        assertEquals(
            listOf(1, 1, 1),
            TranslationRepo.splitIntoBatches(longTexts) { it.length }.map { it.size }
        )

        assertTrue(TranslationRepo.splitIntoBatches(emptyList<String>()) { it.length }.isEmpty())
    }

    @Test
    fun request_matchesTheAzureFormat_andNeverCarriesTheLoginToken() = runBlocking {
        val server = MockWebServer()
        server.enqueue(
            MockResponse().setBody("""[{"translations":[{"text":"Isikole","to":"zu"}]}]""")
        )
        server.start()

        val api = TranslationModule.createTranslatorApi(server.url("/").toString(), "test-key", "southafricanorth")
        val results = api.translate("zu", listOf(TranslateRequestText("School")))
        val request = server.takeRequest()
        server.shutdown()

        assertEquals("Isikole", results[0].translations[0].text)
        assertEquals("POST", request.method)
        assertEquals("/translate?api-version=3.0&suggestedFrom=en&to=zu", request.path)
        assertEquals("""[{"Text":"School"}]""", request.body.readUtf8())
        assertEquals("test-key", request.getHeader("Ocp-Apim-Subscription-Key"))
        assertEquals("southafricanorth", request.getHeader("Ocp-Apim-Subscription-Region"))
        assertNull(request.getHeader("Authorization"))
    }
}
