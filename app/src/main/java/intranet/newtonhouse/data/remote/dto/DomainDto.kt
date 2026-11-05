package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

// ================= ACADEMIC =================

// Matches C# MarkRecordDto
data class MarkRecordDto(
    @SerializedName("resultID")       val resultID: Int,
    @SerializedName("subject")        val subject: String,
    @SerializedName("assessmentName") val assessmentName: String,
    @SerializedName("assessmentType") val assessmentType: String,
    @SerializedName("markObtained")   val markObtained: Double,
    @SerializedName("totalMarks")     val totalMarks: Double,
    @SerializedName("dateRecorded")   val dateRecorded: String,
    @SerializedName("percentage")     val percentage: Double = 0.0
)

// Matches C# AssessmentItemDto
data class AssessmentItemDto(
    @SerializedName("assessmentID") val assessmentID: Int,
    @SerializedName("title")        val title: String,
    @SerializedName("subject")      val subject: String?,
    @SerializedName("type")         val type: String?,
    @SerializedName("totalMark")    val totalMark: Double?,
    @SerializedName("dueDate")      val dueDate: String?,
    @SerializedName("isCompleted")  val isCompleted: Boolean = false
)

// Matches C# TimetableDto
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
    @SerializedName("period")       val period: Int,
    @SerializedName("startTime")    val startTime: String?,
    @SerializedName("endTime")      val endTime: String?
)

// Matches C# AttendanceRecordDto
data class AttendanceDto(
    @SerializedName("attendanceID")       val attendanceID: Int,
    @SerializedName("studentID")          val studentID: Int,
    @SerializedName("studentName")        val studentName: String?,
    @SerializedName("attendanceDate")     val attendanceDate: String,
    @SerializedName("statusID")           val statusID: Int,
    @SerializedName("statusCode")         val statusCode: String?,
    @SerializedName("statusName")         val statusName: String?,
    @SerializedName("notes")              val notes: String?,
    @SerializedName("recordedByStaffID")  val recordedByStaffID: Int?,
    @SerializedName("recordedByStaffName") val recordedByStaffName: String?
)

// Matches C# ReportCardSummaryDto
data class ReportCardSummaryDto(
    @SerializedName("reportCardID")      val reportCardID: Int,
    @SerializedName("studentID")         val studentID: Int,
    @SerializedName("studentName")       val studentName: String?,
    @SerializedName("academicYear")      val academicYear: Int,
    @SerializedName("term")              val term: String,
    @SerializedName("gradeLevel")        val gradeLevel: String?,
    @SerializedName("classTeacherName")  val classTeacherName: String?,
    @SerializedName("overallAverage")    val overallAverage: Double?,
    @SerializedName("statusCode")        val statusCode: String?,
    @SerializedName("publishedAt")       val publishedAt: String?,
    @SerializedName("createdAt")         val createdAt: String?
)

// ================= NOTICES =================

data class NoticeDto(
    @SerializedName("noticeID")    val noticeID: Int,
    @SerializedName("noticeName")  val noticeName: String,
    @SerializedName("noticeType")  val noticeType: String,
    @SerializedName("description") val description: String?,
    @SerializedName("staffID")     val staffID: Int?,
    @SerializedName("staffName")   val staffName: String?,
    @SerializedName("gradeID")     val gradeID: Int?,
    @SerializedName("gradeLevel")  val gradeLevel: String?,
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

// ================= EVENTS =================

data class EventDto(
    @SerializedName("eventID")            val eventID: Int,
    @SerializedName("title")              val title: String,
    @SerializedName("subtitle")           val subtitle: String?,
    @SerializedName("eventType")          val eventType: String?,
    @SerializedName("color")              val color: String?,
    @SerializedName("eventDate")          val eventDate: String,
    @SerializedName("location")           val location: String?,
    @SerializedName("isPublic")           val isPublic: Boolean,
    @SerializedName("createdByStaffID")   val createdByStaffID: Int?,
    @SerializedName("createdByStaffName") val createdByStaffName: String?,
    @SerializedName("createdAt")          val createdAt: String?
)

data class CreateEventRequest(
    @SerializedName("title")     val title: String,
    @SerializedName("subtitle")  val subtitle: String? = null,
    @SerializedName("eventType") val eventType: String = "General",
    @SerializedName("color")     val color: String? = null,
    @SerializedName("eventDate") val eventDate: String,
    @SerializedName("location")  val location: String? = null,
    @SerializedName("isPublic")  val isPublic: Boolean = true
)

// ================= PEOPLE =================

// Matches C# StudentDto (all fields, nullable defaults)
data class StudentDto(
    @SerializedName("studentID")      val studentID: Int,
    @SerializedName("userID")         val userID: Int,
    @SerializedName("studentNumber")  val studentNumber: String?,
    @SerializedName("firstname")      val firstname: String?,
    @SerializedName("lastname")       val lastname: String?,
    @SerializedName("fullname")       val fullname: String?,
    @SerializedName("email")          val email: String?,
    @SerializedName("classID")        val classID: Int,
    @SerializedName("classSymbol")    val classSymbol: String?,
    @SerializedName("gradeID")        val gradeID: Int,
    @SerializedName("gradeLevel")     val gradeLevel: String?,
    @SerializedName("classTeacher")   val classTeacher: String?,
    @SerializedName("dob")            val dob: String?,
    @SerializedName("enrolmentDate")  val enrolmentDate: String?,
    @SerializedName("idNumber")       val idNumber: String?,
    @SerializedName("gender")         val gender: String?,
    @SerializedName("ethnicity")      val ethnicity: String?,
    @SerializedName("homeLanguage")   val homeLanguage: String?,
    @SerializedName("medicalAlert")   val medicalAlert: String?,
    @SerializedName("emergencyName")  val emergencyName: String?,
    @SerializedName("emergencyPhone") val emergencyPhone: String?,
    @SerializedName("wellnessFlag")   val wellnessFlag: Boolean = false,
    @SerializedName("isActive")       val isActive: Boolean = true,
    @SerializedName("attendanceRate") val attendanceRate: Double? = null,
    @SerializedName("age")            val age: Int? = null
)

// Matches C# StaffDto
data class StaffDto(
    @SerializedName("staffID")       val staffID: Int,
    @SerializedName("userID")        val userID: Int,
    @SerializedName("firstname")     val firstname: String?,
    @SerializedName("lastname")      val lastname: String?,
    @SerializedName("fullname")      val fullname: String?,
    @SerializedName("email")         val email: String?,
    @SerializedName("userRole")      val userRole: String?,
    @SerializedName("contactNumber") val contactNumber: String?,
    @SerializedName("createdAt")     val createdAt: String?,
    @SerializedName("modifiedAt")    val modifiedAt: String?,
    @SerializedName("isActive")      val isActive: Boolean = true
)

// Matches C# TeacherContactDto
data class TeacherContactDto(
    @SerializedName("staffID")        val staffID: Int,
    @SerializedName("fullname")       val fullname: String,
    @SerializedName("userRole")       val userRole: String?,
    @SerializedName("email")          val email: String?,
    @SerializedName("contactNumber")  val contactNumber: String?,
    @SerializedName("classTeacherOf") val classTeacherOf: List<String> = emptyList(),
    @SerializedName("subjectsTaught") val subjectsTaught: List<String> = emptyList()
)

// ================= PAYMENTS =================

// Matches C# InvoiceSummaryDto (vw_InvoiceSummary)
data class InvoiceDto(
    @SerializedName("invoiceID")     val invoiceID: Int,
    @SerializedName("invoiceNumber") val invoiceNumber: String?,
    @SerializedName("studentID")     val studentID: Int,
    @SerializedName("studentName")   val studentName: String?,
    @SerializedName("gradeName")     val gradeName: String?,
    @SerializedName("feeTypeName")   val feeTypeName: String?,
    @SerializedName("amount")        val amount: Double,
    @SerializedName("amountPaid")    val amountPaid: Double,
    @SerializedName("balance")       val balance: Double?,
    @SerializedName("issueDate")     val issueDate: String,
    @SerializedName("dueDate")       val dueDate: String,
    @SerializedName("academicYear")  val academicYear: Int,
    @SerializedName("term")          val term: String?,
    @SerializedName("statusCode")    val statusCode: String?,
    @SerializedName("statusName")    val statusName: String?,
    @SerializedName("isOverdue")     val isOverdue: Boolean? = null
)

// ================= LOCATIONS =================

data class LocationDto(
    @SerializedName("locationID")  val locationID: Int,
    @SerializedName("name")        val name: String,
    @SerializedName("description") val description: String?,
    @SerializedName("mapURL")      val mapURL: String?
)

// ================= MEDIA =================

data class MediaDto(
    @SerializedName("mediaID")           val mediaID: Int,
    @SerializedName("fileURL")           val fileURL: String,
    @SerializedName("mediaType")         val mediaType: String,
    @SerializedName("description")       val description: String?,
    @SerializedName("gradeID")           val gradeID: Int?,
    @SerializedName("gradeLevel")        val gradeLevel: String?,
    @SerializedName("uploadedByStaffID") val uploadedByStaffID: Int?,
    @SerializedName("uploadedByStaffName") val uploadedByStaffName: String?,
    @SerializedName("eventDate")         val eventDate: String?,
    @SerializedName("uploadedAt")        val uploadedAt: String
)

// ================= TRANSPORT =================

data class TransportRouteDto(
    @SerializedName(value = "routeName", alternate = ["RouteName"])
    val routeName: String,
    @SerializedName(value = "driverName", alternate = ["DriverName"])
    val driverName: String,
    @SerializedName(value = "driverPhone", alternate = ["DriverPhone"])
    val driverPhone: String,
    @SerializedName(value = "eta", alternate = ["ETA", "eTA"])
    val eta: String,
    @SerializedName(value = "status", alternate = ["Status"])
    val status: String
)

// ================= REQUEST WRAPPERS =================

data class StudentIdRequest(
    @SerializedName("studentId") val studentId: Int
)

data class UserIdRequest(
    @SerializedName("userId") val userId: Int
)

data class EmptyRequest(
    @SerializedName("dummy") val dummy: String = ""
)

// ================= CONSENT =================
data class ConsentCurrentDto(
    @SerializedName("studentID")    val studentID: Int,
    @SerializedName("consentTypeID") val consentTypeID: Int,
    @SerializedName("consentCode")  val consentCode: String,
    @SerializedName("consentName")  val consentName: String,
    @SerializedName("isRequired")   val isRequired: Boolean,
    @SerializedName("currentFormVersion") val currentFormVersion: Int = 0,
    @SerializedName("signedAt")     val signedAt: String? = null,
    @SerializedName("signedVersion") val signedVersion: Int? = null,
    @SerializedName("isSigned")     val isSigned: Boolean? = null,
    @SerializedName("isSignedThisYear") val isSignedThisYear: Boolean? = null
)

data class SignConsentRequest(
    @SerializedName("studentID")     val studentID: Int,
    @SerializedName("consentTypeID") val consentTypeID: Int,
    @SerializedName("notes")         val notes: String?
)

data class ConsentReceiptDto(
    @SerializedName("consentID")      val consentID: Int,
    @SerializedName("consentTypeName") val consentTypeName: String?,
    @SerializedName("signedAt")       val signedAt: String?,
    @SerializedName("ipAddress")      val ipAddress: String?,
    @SerializedName("studentName")    val studentName: String?,
    @SerializedName("parentName")     val parentName: String?
)

// ================= CREATESTUDENTWITHPARENT=================
data class CreateStudentWithParentRequest(
    @SerializedName("firstname")            val firstname: String,
    @SerializedName("lastname")             val lastname: String,
    @SerializedName("email")                val email: String,
    @SerializedName("password")             val password: String = "Student@123",
    @SerializedName("dob")                  val dob: String = "2010-01-01",
    @SerializedName("enrolmentDate")        val enrolmentDate: String = "2026-01-15",
    @SerializedName("classID")              val classID: Int,
    @SerializedName("gradeID")              val gradeID: Int?,
    @SerializedName("idNumber")             val idNumber: String?,
    @SerializedName("gender")               val gender: String? = null,
    @SerializedName("ethnicity")            val ethnicity: String? = null,
    @SerializedName("homeLanguage")         val homeLanguage: String? = null,
    @SerializedName("subjectIDs")           val subjectIDs: List<Int> = emptyList(),
    @SerializedName("parentFirstname")      val parentFirstname: String,
    @SerializedName("parentLastname")       val parentLastname: String,
    @SerializedName("parentEmail")          val parentEmail: String,
    @SerializedName("parentPassword")       val parentPassword: String = "Parent@123",
    @SerializedName("parentPhone")          val parentPhone: String,
    @SerializedName("parentRelationship")   val parentRelationship: String = "Guardian",
    @SerializedName("parentAddressLine1")   val parentAddressLine1: String,
    @SerializedName("parentAddressSuburb")  val parentAddressSuburb: String,
    @SerializedName("parentAddressCity")    val parentAddressCity: String,
    @SerializedName("parentAddressProvince") val parentAddressProvince: String,
    @SerializedName("parentAddressPostalCode") val parentAddressPostalCode: String
)

data class ClassTeacherAssignmentRequest(
    @SerializedName("staffID") val staffId: Int,
    @SerializedName("classID") val classId: Int
)