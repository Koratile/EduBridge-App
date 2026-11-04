package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

data class TimetableDto(
    @SerializedName("timetableId")  val timetableId: String,
    @SerializedName("studentId")    val studentId: String,
    @SerializedName("academicYear") val academicYear: Int,
    @SerializedName("term")         val term: Int,
    @SerializedName("periods")      val periods: List<ClassPeriodDto> = emptyList() // 👈 Crucial!
)

data class ClassPeriodDto(
    @SerializedName("periodId")    val periodId: String,
    @SerializedName("timetableId") val timetableId: String,
    @SerializedName("subjectId")   val subjectId: String,
    @SerializedName("subjectName") val subjectName: String,
    @SerializedName("teacherName") val teacherName: String,
    @SerializedName("location")    val location: String? = null,
    @SerializedName("dayOfWeek")   val dayOfWeek: Int,
    @SerializedName("startTime")   val startTime: String,
    @SerializedName("endTime")     val endTime: String
)