package intranet.newtonhouse.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import intranet.newtonhouse.data.local.entity.*
import kotlinx.coroutines.flow.Flow
import intranet.newtonhouse.data.model.SyncStatus
import retrofit2.http.Query

@Dao
interface MarkDao {
    @Query("SELECT * FROM marks WHERE studentId = :studentId")
    fun observeByStudent(studentId: String): Flow<List<MarkEntity>>

    @Query("DELETE FROM marks WHERE studentId = :studentId")
    suspend fun clearForStudent(studentId: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(marks: List<MarkEntity>)
}

@Dao
interface AttendanceDao {
    @Query("SELECT * FROM attendance WHERE studentId = :studentId ORDER BY date DESC")
    fun observeByStudent(studentId: String): Flow<List<AttendanceEntity>>

    @Query("SELECT * FROM attendance WHERE studentId = :studentId AND date BETWEEN :from AND :to")
    fun observeByRange(studentId: String, from: String, to: String): Flow<List<AttendanceEntity>>

    @Query("DELETE FROM attendance WHERE studentId = :studentId")
    suspend fun clearForStudent(studentId: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(attendance: List<AttendanceEntity>)
}

@Dao
interface TimetableDao {
    @Query("SELECT * FROM timetables WHERE studentId = :studentId LIMIT 1")
    fun observeTimetable(studentId: String): Flow<TimetableEntity?>

    @Query("SELECT * FROM class_periods WHERE timetableId = :timetableId")
    fun observePeriods(timetableId: String): Flow<List<ClassPeriodEntity>>

    @Transaction
    suspend fun replaceTimetable(timetable: TimetableEntity, periods: List<ClassPeriodEntity>) {
        // Implementation for replacing timetable
    }
}

@Dao
interface UserDao {
    @Query("SELECT * FROM users LIMIT 1")
    fun observeCurrent(): Flow<UserEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(user: UserEntity)

    @Query("DELETE FROM users")
    suspend fun clear()
}

@Dao
interface NoticeDao {
    @Query("SELECT * FROM notices ORDER BY publishedAt DESC")
    fun observeAll(): Flow<List<NoticeEntity>>

    @Query("SELECT COUNT(*) FROM notices WHERE isRead = 0")
    fun observeUnreadCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(notices: List<NoticeEntity>)

    @Query("UPDATE notices SET isRead = 1 WHERE noticeId = :noticeId")
    suspend fun markRead(noticeId: String)
}

@Dao
interface MessageDao {
    @Query("SELECT * FROM messages ORDER BY sentAt DESC")
    fun observeInbox(): Flow<List<MessageEntity>>

    @Query("SELECT COUNT(*) FROM messages WHERE readAt IS NULL")
    fun observeUnreadCount(): Flow<Int>

    @Query("SELECT * FROM messages WHERE messageId = :messageId")
    fun observeById(messageId: String): Flow<MessageEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(messages: List<MessageEntity>)

    @Query("UPDATE messages SET readAt = :readAt WHERE messageId = :messageId")
    suspend fun markRead(messageId: String, readAt: String)
}

@Dao
interface StudentDao {
    @Query("SELECT * FROM students")
    fun observeAll(): Flow<List<StudentEntity>>

    @Query("SELECT * FROM students WHERE studentId = :studentId")
    fun observeById(studentId: String): Flow<StudentEntity?>

    @Query("SELECT * FROM students WHERE studentId = :studentId LIMIT 1")
    suspend fun getById(studentId: String): StudentEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(students: List<StudentEntity>)
}

@Dao
interface SettingsDao {
    @Query("SELECT * FROM settings WHERE userId = :userId")
    fun observe(userId: String): Flow<SettingsEntity?>

    @Query("SELECT * FROM settings WHERE userId = :userId")
    suspend fun get(userId: String): SettingsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(settings: SettingsEntity)
}

@Dao
interface SyncOperationDao {
    @Query("SELECT COUNT(*) FROM sync_operations WHERE syncStatus = :status")
    fun observePendingCount(status: SyncStatus = SyncStatus.PENDING): Flow<Int>

    @Query("SELECT * FROM sync_operations WHERE syncStatus = :status")
    fun observePending(status: SyncStatus = SyncStatus.PENDING): Flow<List<SyncOperationEntity>>

    @Query("SELECT * FROM sync_operations WHERE syncStatus = :status")
    suspend fun getPending(status: SyncStatus = SyncStatus.PENDING): List<SyncOperationEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(operation: SyncOperationEntity)

    @Query("UPDATE sync_operations SET syncStatus = :success WHERE operationId IN (:ids)")
    suspend fun markSucceeded(ids: List<String>, success: SyncStatus = SyncStatus.SUCCESS)

    @Query("UPDATE sync_operations SET syncStatus = :failed WHERE operationId IN (:ids)")
    suspend fun markFailed(ids: List<String>, failed: SyncStatus = SyncStatus.FAILED)

    @Query("DELETE FROM sync_operations WHERE syncStatus = :success")
    suspend fun clearSucceeded(success: SyncStatus = SyncStatus.SUCCESS)

    @Query("UPDATE sync_operations SET syncStatus = :pending WHERE syncStatus = :failed")
    suspend fun requeueFailed(pending: SyncStatus = SyncStatus.PENDING, failed: SyncStatus = SyncStatus.FAILED)

    @Query("DELETE FROM sync_operations WHERE syncStatus = :failed")
    suspend fun clearFailed(failed: SyncStatus = SyncStatus.FAILED)

    @Query("DELETE FROM sync_operations")
    suspend fun clear()
}