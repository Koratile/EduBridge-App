package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

// From OperationsController.GetNotices
data class NoticeDto(
    @SerializedName("noticeID")   val noticeID: Int,
    @SerializedName("noticeName") val noticeName: String,
    @SerializedName("noticeType") val noticeType: String,     // "General" | "Academic" | "Urgent" | …
    @SerializedName("description") val description: String,
    @SerializedName("staffID")    val staffID: Int?,
    @SerializedName("staffName")  val staffName: String,
    @SerializedName("gradeID")    val gradeID: Int?,
    @SerializedName("gradeLevel") val gradeLevel: String?,
    @SerializedName("datePosted") val datePosted: String,     // ISO-8601 from C#
    @SerializedName("isPinned")   val isPinned: Boolean
)