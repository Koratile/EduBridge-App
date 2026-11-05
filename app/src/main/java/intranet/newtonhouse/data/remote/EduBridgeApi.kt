package intranet.newtonhouse.data.remote

import intranet.newtonhouse.data.remote.dto.ApiResponse
import intranet.newtonhouse.data.remote.dto.CreateNoticeRequest
import intranet.newtonhouse.data.remote.dto.EmptyRequest
import intranet.newtonhouse.data.remote.dto.InvoiceDto
import intranet.newtonhouse.data.remote.dto.LoginRequest
import intranet.newtonhouse.data.remote.dto.LoginResponse
import intranet.newtonhouse.data.remote.dto.MarkRecordDto
import intranet.newtonhouse.data.remote.dto.NoticeDto
import intranet.newtonhouse.data.remote.dto.StudentIdRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface EduBridgeApi {

    // ── AUTH ──
    @POST("api/Auth/login")
    suspend fun login(@Body request: LoginRequest): Response<ApiResponse<LoginResponse>>

    // ── ACADEMIC ──
    @POST("api/Academic/student/marks")
    suspend fun getStudentMarks(
        @Header("Authorization") token: String,
        @Body request: StudentIdRequest
    ): Response<ApiResponse<List<MarkRecordDto>>>

    // ── NOTICES ──
    @POST("api/Operations/notices")
    suspend fun getNotices(
        @Header("Authorization") token: String,
        @Body request: EmptyRequest = EmptyRequest()
    ): Response<ApiResponse<List<NoticeDto>>>

    @POST("api/Operations/notices/create")
    suspend fun createNotice(
        @Header("Authorization") token: String,
        @Body request: CreateNoticeRequest
    ): Response<ApiResponse<Unit>>

    // ── PAYMENTS ──
    @POST("api/Payments/student/invoices")
    suspend fun getStudentInvoices(
        @Header("Authorization") token: String,
        @Body request: StudentIdRequest
    ): Response<ApiResponse<List<InvoiceDto>>>
}