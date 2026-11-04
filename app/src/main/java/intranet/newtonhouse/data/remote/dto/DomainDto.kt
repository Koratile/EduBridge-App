package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

// ============================================================
// ACADEMIC — C# AcademicController.cs
// ============================================================

data class MarkRecordDto(
    @SerializedName("resultID")       val resultID: Int,
    @SerializedName("subject")        val subject: String,
    @SerializedName("assessmentName") val assessmentName: String,
    @SerializedName("assessmentType") val assessmentType: String,
    @SerializedName("markObtained")   val markObtained: Double,
    @SerializedName("totalMarks")     val totalMarks: Double,
    @SerializedName("dateRecorded")   val dateRecorded: String? = null
)

data class AssessmentDto(
    @SerializedName("assessmentID")         val assessmentID: Int,
    @SerializedName("title")                val title: String,
    @SerializedName("assessmentTypeCode")   val assessmentTypeCode: String?,
    @SerializedName("assessmentStatusCode") val assessmentStatusCode: String?,
    @SerializedName("subjectName")          val subjectName: String?,
    @SerializedName("gradeLevel")           val gradeLevel: String?,
    @SerializedName("dueDate")              val dueDate: String?,
    @SerializedName("totalMark")            val totalMark: Double?
)

data class ReportCardSummaryDto(
    @SerializedName("reportCardID")   val reportCardID: Int,
    @SerializedName("studentID")      val studentID: Int,
    @SerializedName("term")           val term: String,
    @SerializedName("academicYear")   val academicYear: Int,
    @SerializedName("gradeLevel")     val gradeLevel: String?,
    @SerializedName("overallAverage") val overallAverage: Double?,
    @SerializedName("statusCode")     val statusCode: String?
)

data class TeacherStudentDto(
    @SerializedName("subjectID")   val subjectID: Int,
    @SerializedName("subjectName") val subjectName: String,
    @SerializedName("studentID")   val studentID: Int,
    @SerializedName("studentName") val studentName: String,
    @SerializedName("gradeName")   val gradeName: String,
    @SerializedName("currentMark") val currentMark: Double
)

data class SubjectSummaryDto(
    @SerializedName("subjectID")    val subjectID: Int,
    @SerializedName("subjectName")  val subjectName: String,
    @SerializedName("description")  val description: String?,
    @SerializedName("teacherName")  val teacherName: String?,
    @SerializedName("currentMark")  val currentMark: Double
)

data class TeacherSummaryDto(
    @SerializedName("staffID")  val staffID: Int,
    @SerializedName("fullName") val fullName: String,
    @SerializedName("subject")  val subject: String?,
    @SerializedName("email")    val email: String?,
    @SerializedName("phone")    val phone: String?
)

data class AcademicTrendPointDto(
    @SerializedName("term")           val term: String,
    @SerializedName("overallAverage") val overallAverage: Double
)

data class TeacherCommentSummaryDto(
    @SerializedName("commentID")   val commentID: Int,
    @SerializedName("comment")     val comment: String,
    @SerializedName("commentDate") val commentDate: String,
    @SerializedName("staffName")   val staffName: String?
)

data class LearningSupportUpdateDto(
    @SerializedName("updateID")     val updateID: Int,
    @SerializedName("studentID")    val studentID: Int,
    @SerializedName("title")        val title: String?,
    @SerializedName("categoryID")   val categoryID: Int = 0,
    @SerializedName("categoryName") val categoryName: String?,
    @SerializedName("update")       val update: String?,
    @SerializedName("nextSteps")    val nextSteps: String? = null,
    @SerializedName("supportStaff") val supportStaff: String?,
    @SerializedName("datePosted")   val datePosted: String?
)

// Attendance
data class AttendanceDto(
    @SerializedName("attendanceID") val attendanceID: Int,
    @SerializedName("studentID")    val studentID: Int,
    @SerializedName("date")         val date: String,
    @SerializedName("status")       val status: String,
    @SerializedName("comment")      val comment: String? = null
)

// Timetable
data class TimetableDto(
    @SerializedName("timetableID")  val timetableID: Int,
    @SerializedName("gradeID")      val gradeID: Int,
    @SerializedName("gradeLevel")   val gradeLevel: String?,
    @SerializedName("subjectID")    val subjectID: Int,
    @SerializedName("subjectName")  val subjectName: String,
    @SerializedName("staffID")      val staffID: Int?,
    @SerializedName("staffName")    val staffName: String?,
    @SerializedName("locationID")   val locationID: Int?,
    @SerializedName("locationName") val locationName: String?,
    @SerializedName("dayOfWeek")    val dayOfWeek: Int,
    @SerializedName("period")       val period: Int
)

// ============================================================
// NOTICES / OPERATIONS — C# OperationsController.cs
// ============================================================

data class NoticeDto(
    @SerializedName("noticeID")    val noticeID: Int,
    @SerializedName("noticeName")  val noticeName: String,
    @SerializedName("noticeType")  val noticeType: String,
    @SerializedName("description") val description: String?,
    @SerializedName("staffID")     val staffID: Int? = null,
    @SerializedName("staffName")   val staffName: String?,
    @SerializedName("gradeID")     val gradeID: Int? = null,
    @SerializedName("gradeLevel")  val gradeLevel: String? = null,
    @SerializedName("datePosted")  val datePosted: String,
    @SerializedName("isPinned")    val isPinned: Boolean
)

data class CreateNoticeRequest(
    @SerializedName("noticeName")  val noticeName: String,
    @SerializedName("noticeType")  val noticeType: String = "General",
    @SerializedName("description") val description: String,
    @SerializedName("gradeID")     val gradeID: Int? = null,
    @SerializedName("isPinned")    val isPinned: Boolean = false
)

data class EventDto(
    @SerializedName("eventID")            val eventID: Int = 0,
    @SerializedName("title")              val title: String,
    @SerializedName("subtitle")           val subtitle: String?,
    @SerializedName("eventType")          val eventType: String?,
    @SerializedName("color")              val color: String? = null,
    @SerializedName("eventDate")          val eventDate: String,
    @SerializedName("location")           val location: String?,
    @SerializedName("isPublic")           val isPublic: Boolean = true,
    @SerializedName("createdByStaffID")   val createdByStaffID: Int? = null,
    @SerializedName("createdByStaffName") val createdByStaffName: String? = null
)

data class CreateEventRequest(
    @SerializedName("title")     val title: String,
    @SerializedName("subtitle")  val subtitle: String? = null,
    @SerializedName("eventType") val eventType: String = "General",
    @SerializedName("color")     val color: String = "teal",
    @SerializedName("eventDate") val eventDate: String,
    @SerializedName("location")  val location: String? = null,
    @SerializedName("isPublic")  val isPublic: Boolean = true
)

data class LocationDto(
    @SerializedName("locationID")  val locationID: Int,
    @SerializedName("name")        val name: String,
    @SerializedName("description") val description: String?,
    @SerializedName("mapURL")      val mapURL: String?
)

data class MediaDto(
    @SerializedName("mediaID")            val mediaID: Int = 0,
    @SerializedName("fileURL")            val fileURL: String = "",
    @SerializedName("mediaType")          val mediaType: String = "",
    @SerializedName("description")        val description: String? = null,
    @SerializedName("gradeID")            val gradeID: Int? = null,
    @SerializedName("gradeLevel")         val gradeLevel: String? = null,
    @SerializedName("uploadedByStaffName") val uploadedByStaffName: String? = null,
    @SerializedName("eventDate")          val eventDate: String? = null
)

// ============================================================
// PEOPLE — C# PeopleController.cs
// ============================================================

data class StudentDto(
    @SerializedName("studentID")     val studentID: Int,
    @SerializedName("studentNumber") val studentNumber: String? = null,
    @SerializedName("userID")        val userID: Int,
    @SerializedName("fullname")      val fullname: String?,
    @SerializedName("email")         val email: String? = null,
    @SerializedName("classID")       val classID: Int,
    @SerializedName("classSymbol")   val classSymbol: String? = null,
    @SerializedName("gradeID")       val gradeID: Int,
    @SerializedName("gradeLevel")    val gradeLevel: String? = null,
    @SerializedName("isActive")      val isActive: Boolean = true
)

data class StaffDto(
    @SerializedName("staffID")       val staffID: Int,
    @SerializedName("userID")        val userID: Int = 0,
    @SerializedName("firstname")     val firstname: String? = null,
    @SerializedName("lastname")      val lastname: String? = null,
    @SerializedName("fullname")      val fullname: String?,
    @SerializedName("email")         val email: String?,
    @SerializedName("userRole")      val userRole: String?,
    @SerializedName("contactNumber") val contactNumber: String?,
    @SerializedName("isActive")      val isActive: Boolean = true
)

data class TeacherContactDto(
    @SerializedName("staffID")       val staffID: Int,
    @SerializedName("fullname")      val fullname: String,
    @SerializedName("userRole")      val userRole: String?,
    @SerializedName("email")         val email: String?,
    @SerializedName("contactNumber") val contactNumber: String?,
    @SerializedName("classTeacherOf") val classTeacherOf: List<String>? = emptyList(),
    @SerializedName("subjectsTaught") val subjectsTaught: List<String>? = emptyList()
)

// ============================================================
// PAYMENTS — C# PaymentsController.cs
// ============================================================

data class InvoiceDto(
    @SerializedName("invoiceID")     val invoiceID: Int,
    @SerializedName("invoiceNumber") val invoiceNumber: String?,
    @SerializedName("studentName")   val studentName: String? = null,
    @SerializedName("feeTypeName")   val feeTypeName: String?,
    @SerializedName("amount")        val amount: Double,
    @SerializedName("amountPaid")    val amountPaid: Double,
    @SerializedName("balance")       val balance: Double,
    @SerializedName("statusName")    val statusName: String?,
    @SerializedName("dueDate")       val dueDate: String?
)

// ============================================================
// REQUEST WRAPPERS (for POST bodies)
// ============================================================

data class StudentIdRequest(
    @SerializedName("studentId") val studentId: Int
)

data class UserIdRequest(
    @SerializedName("userId") val userId: Int
)

data class EmptyRequest(
    @SerializedName("dummy") val dummy: String = ""
)