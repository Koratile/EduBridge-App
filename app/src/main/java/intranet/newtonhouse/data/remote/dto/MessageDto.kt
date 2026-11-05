package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

/** GET /api/messages — response element. */
data class MessageDto(
    @SerializedName("messageId")   val messageId: Int,
    @SerializedName("senderId")    val senderId: Int,
    @SerializedName("senderName")  val senderName: String,
    @SerializedName("recipientId") val recipientId: Int,
    @SerializedName("subject")     val subject: String,
    @SerializedName("body")        val body: String,
    @SerializedName("sentAt")      val sentAt: String,
    @SerializedName("readAt")      val readAt: String? = null
)