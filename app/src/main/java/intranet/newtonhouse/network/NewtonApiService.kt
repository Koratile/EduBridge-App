package intranet.newtonhouse.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface NewtonApiService {

    // ── AUTH ──
    @POST("api/Auth/login")
    suspend fun login(@Body request: LoginRequest): Response<ApiResponse<LoginResponseDto>>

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

    // ── PEOPLE ──
    @POST("api/People/student/by-user")
    suspend fun getStudentIdByUserId(
        @Header("Authorization") token: String,
        @Body request: UserIdRequest
    ): Response<ApiResponse<Int?>>

    // ── PAYMENTS ──
    @POST("api/Payments/student/invoices")
    suspend fun getStudentInvoices(
        @Header("Authorization") token: String,
        @Body request: StudentIdRequest
    ): Response<ApiResponse<List<InvoiceDto>>>
}