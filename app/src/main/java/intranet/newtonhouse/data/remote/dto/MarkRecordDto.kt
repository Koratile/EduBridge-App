package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

// From AcademicController.GetStudentMarks
data class MarkRecordDto(
    @SerializedName("resultID")       val resultID: Int,
    @SerializedName("subject")        val subject: String,
    @SerializedName("assessmentName") val assessmentName: String,
    @SerializedName("assessmentType") val assessmentType: String,
    @SerializedName("markObtained")   val markObtained: Double,
    @SerializedName("totalMarks")     val totalMarks: Double,
    @SerializedName("dateRecorded")   val dateRecorded: String
)