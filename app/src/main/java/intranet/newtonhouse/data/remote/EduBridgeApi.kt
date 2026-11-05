package intranet.newtonhouse.data.remote

import intranet.newtonhouse.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface EduBridgeApi {

    // Auth
    @POST("api/Auth/login")
    suspend fun login(@Body request: LoginRequest): Response<ApiResponse<LoginResponse>>

    // Academic
    @POST("api/Academic/student/marks")
    suspend fun getStudentMarks(
        @Header("Authorization") token: String,
        @Body request: StudentIdRequest
    ): Response<ApiResponse<List<MarkRecordDto>>>

    @POST("api/Academic/student/assessments")
    suspend fun getStudentAssessments(
        @Header("Authorization") token: String,
        @Body request: StudentIdRequest
    ): Response<ApiResponse<List<AssessmentItemDto>>>

    @POST("api/Academic/student/report-cards")
    suspend fun getStudentReportCards(
        @Header("Authorization") token: String,
        @Body request: StudentIdRequest
    ): Response<ApiResponse<List<ReportCardSummaryDto>>>

    // Notices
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

    // Events
    @POST("api/Operations/events")
    suspend fun getEvents(
        @Header("Authorization") token: String,
        @Body request: EmptyRequest = EmptyRequest()
    ): Response<ApiResponse<List<EventDto>>>

    @POST("api/Operations/events/create")
    suspend fun createEvent(
        @Header("Authorization") token: String,
        @Body request: CreateEventRequest
    ): Response<ApiResponse<EventDto>>

    // Payments
    @POST("api/Payments/student/invoices")
    suspend fun getStudentInvoices(
        @Header("Authorization") token: String,
        @Body request: StudentIdRequest
    ): Response<ApiResponse<List<InvoiceDto>>>

    // People
    @POST("api/People/student/by-user")
    suspend fun getStudentIdByUserId(
        @Header("Authorization") token: String,
        @Body request: UserIdRequest
    ): Response<ApiResponse<Int?>>

    @POST("api/People/students")
    suspend fun getStudents(
        @Header("Authorization") token: String,
        @Body request: EmptyRequest = EmptyRequest()
    ): Response<ApiResponse<List<StudentDto>>>

    @POST("api/People/staff")
    suspend fun getStaff(
        @Header("Authorization") token: String,
        @Body request: EmptyRequest = EmptyRequest()
    ): Response<ApiResponse<List<StaffDto>>>

    @POST("api/People/contacts")
    suspend fun getContacts(
        @Header("Authorization") token: String,
        @Body request: EmptyRequest = EmptyRequest()
    ): Response<ApiResponse<List<TeacherContactDto>>>

    // Locations & Media
    @POST("api/Operations/locations")
    suspend fun getLocations(
        @Header("Authorization") token: String,
        @Body request: EmptyRequest = EmptyRequest()
    ): Response<ApiResponse<List<LocationDto>>>

    @POST("api/Operations")
    suspend fun getMedia(
        @Header("Authorization") token: String,
        @Body request: EmptyRequest = EmptyRequest()
    ): Response<ApiResponse<List<MediaDto>>>

    // Transport
    @POST("api/Transport/routes")
    suspend fun getTransportRoutes(
        @Header("Authorization") token: String,
        @Body request: EmptyRequest = EmptyRequest()
    ): Response<ApiResponse<List<TransportRouteDto>>>

    @POST("api/Consent/student")
    suspend fun getStudentConsents(
        @Header("Authorization") token: String,
        @Body request: StudentIdRequest
    ): Response<ApiResponse<List<ConsentCurrentDto>>>

    @POST("api/Consent/sign")
    suspend fun signConsent(
        @Header("Authorization") token: String,
        @Body request: SignConsentRequest
    ): Response<ApiResponse<ConsentReceiptDto>>

    //Admin actions
    @POST("api/Admin/students/with-parent")
    suspend fun createStudentWithParent(
        @Header("Authorization") token: String,
        @Body request: CreateStudentWithParentRequest
    ): Response<ApiResponse<Boolean>>

    @POST("api/Admin/allocations/class-teacher")
    suspend fun assignClassTeacher(
        @Header("Authorization") token: String,
        @Body request: ClassTeacherAssignmentRequest
    ): Response<ApiResponse<Boolean>>
}