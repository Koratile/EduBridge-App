package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

/** POST /api/sync — request body. */
data class SyncBatchDto(
    @SerializedName("deviceId")        val deviceId: String,
    @SerializedName("clientTimestamp") val clientTimestamp: String,
    @SerializedName("operations")      val operations: List<SyncOperationDto>
)

/** One pending operation inside a `SyncBatchDto`. */
data class SyncOperationDto(
    @SerializedName("operationId")     val operationId: String,
    @SerializedName("entityType")      val entityType: String,
    @SerializedName("entityId")        val entityId: String,
    @SerializedName("operationType")   val operationType: String,
    @SerializedName("payload")         val payload: String,
    @SerializedName("clientTimestamp") val clientTimestamp: String
)

/** POST /api/sync — response body. */
data class SyncResultDto(
    @SerializedName("succeeded")       val succeeded: List<SyncOperationResultDto>,
    @SerializedName("failed")          val failed: List<SyncOperationResultDto>,
    @SerializedName("serverTimestamp") val serverTimestamp: String
)

/** One result inside a `SyncResultDto`. */
data class SyncOperationResultDto(
    @SerializedName("operationId") val operationId: String,
    @SerializedName("status")      val status: String,
    @SerializedName("message")     val message: String? = null
)

/** GET /api/sync/status — response body. */
data class SyncStatusDto(
    @SerializedName("lastSyncAt")      val lastSyncAt: String?,
    @SerializedName("pendingCount")    val pendingCount: Int,
    @SerializedName("serverTimestamp") val serverTimestamp: String
)

// The API interface uses `SyncMarkRecordDto` but the response body is actually SyncResultDto
typealias SyncMarkRecordDto = SyncResultDto