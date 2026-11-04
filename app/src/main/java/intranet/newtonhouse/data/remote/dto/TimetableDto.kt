package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

// From AcademicController.GetTimetable — endpoint returns IEnumerable<TimetableDto>
// NOT wrapped in a period container.
data class TimetableDto(
    @SerializedName("timetableID") val timetableID: Int,
    @SerializedName("gradeID")     val gradeID: Int,
    @SerializedName("gradeLevel")  val gradeLevel: String?,
    @SerializedName("subjectID")   val subjectID: Int,
    @SerializedName("subjectName") val subjectName: String,
    @SerializedName("staffID")     val staffID: Int?,
    @SerializedName("staffName")   val staffName: String?,
    @SerializedName("locationID")  val locationID: Int?,
    @SerializedName("locationName") val locationName: String?,
    @SerializedName("dayOfWeek")   val dayOfWeek: Int,   // 1..7
    @SerializedName("period")      val period: Int       // 1..12
)