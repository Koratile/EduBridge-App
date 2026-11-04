package intranet.newtownhouse.data.repository

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import intranet.newtownhouse.data.mapper.toDomain
import intranet.newtownhouse.data.local.dao.*
import intranet.newtownhouse.data.local.dao.NoticeDao
import intranet.newtownhouse.data.mapper.*
import intranet.newtownhouse.data.mapper.toEntity
import intranet.newtownhouse.data.remote.*
import intranet.newtownhouse.data.model.*
import intranet.newtownhouse.util.Resource
import kotlinx.coroutines.flow.*
import java.io.*
import java.time.Instant.*
import javax.inject.*

@Singleton
class CommunicationRepository @Inject constructor(
    private val api: EduBridgeApi,
    private val noticeDao: NoticeDao,
    private val messageDao: MessageDao
) {
    private companion object { const val TAG = "EduBridge-Repo-Comm" }

    // ── Notices ──────────────────────────────────────────
    fun observeNotices(): Flow<List<Notice>> =
        noticeDao.observeAll().map { list -> list.map { it.toDomain() } }

    fun observeUnreadNoticeCount(): Flow<Int> = noticeDao.observeUnreadCount()

    suspend fun refreshNotices(): Resource<List<Notice>> = try {
        Log.d(TAG, "Fetching notices")
        val dtos = api.getNotices()
        noticeDao.upsertAll(dtos.map { it.toEntity() })
        Log.d(TAG, "Cached ${dtos.size} notices")
        Resource.Success(dtos.map { it.toDomain() })
    } catch (e: IOException) {
        Log.e(TAG, "Network failure fetching notices", e)
        Resource.Error("Offline — showing cached notices", e)
    }

    suspend fun markNoticeRead(noticeId: String) {
        Log.d(TAG, "Marking notice read: $noticeId")
        noticeDao.markRead(noticeId)
    }

    // ── Messages ─────────────────────────────────────────
    fun observeInbox(): Flow<List<Message>> =
        messageDao.observeInbox().map { list -> list.map { it.toDomain() } }

    fun observeUnreadMessageCount(): Flow<Int> = messageDao.observeUnreadCount()

    fun observeMessage(messageId: String): Flow<Message?> =
        messageDao.observeById(messageId).map { it?.toDomain() }

    suspend fun refreshMessages(): Resource<List<Message>> = try {
        Log.d(TAG, "Fetching messages")
        val dtos = api.getMessages()
        messageDao.upsertAll(dtos.map { it.toEntity() })
        Log.d(TAG, "Cached ${dtos.size} messages")
        Resource.Success(dtos.map { it.toDomain() })
    } catch (e: IOException) {
        Log.e(TAG, "Network failure fetching messages", e)
        Resource.Error("Offline — showing cached messages", e)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun markMessageRead(messageId: String) {
        Log.d(TAG, "Marking message read: $messageId")
        messageDao.markRead(messageId, now().toString())
    }
}