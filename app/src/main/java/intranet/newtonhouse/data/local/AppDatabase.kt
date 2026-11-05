package intranet.newtonhouse.data.local

import androidx.room.TypeConverters
import androidx.room3.Database
import androidx.room3.RoomDatabase
import intranet.newtonhouse.data.local.dao.*
import intranet.newtonhouse.data.local.entity.*

@Database(
    entities = [
        UserEntity::class,
        StudentEntity::class,
        MarkEntity::class,
        AttendanceEntity::class,
        TimetableEntity::class,
        ClassPeriodEntity::class,
        NoticeEntity::class,
        MessageEntity::class,
        SettingsEntity::class,
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class EduBridgeDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun studentDao(): StudentDao
    abstract fun markDao(): MarkDao
    abstract fun attendanceDao(): AttendanceDao
    abstract fun timetableDao(): TimetableDao
    abstract fun noticeDao(): NoticeDao
    abstract fun messageDao(): MessageDao
    abstract fun settingsDao(): SettingsDao
    abstract fun syncOperationDao(): SyncOperationDao

    companion object {
        const val DATABASE_NAME = "edubridge.db"
    }
}