package intranet.newtonhouse.data.remote

import intranet.newtonhouse.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface EduBridgeApi {

    // ============================================================
    // AUTH — AuthController.cs
    // ============================================================
    @POST("api/Auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<ApiResponse<LoginResponse>>

    // ============================================================
    // ACADEMIC — AcademicController.cs
    // ============================================================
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

    @POST("api/Academic/student/attendance")
    suspend fun getStudentAttendance(
        @Header("Authorization") token: String,
        @Body request: StudentIdRequest
    ): Response<ApiResponse<List<AttendanceDto>>>

    @POST("api/Academic/student/timetable")
    suspend fun getStudentTimetable(
        @Header("Authorization") token: String,
        @Body request: StudentIdRequest
    ): Response<ApiResponse<List<TimetableDto>>>

    // ============================================================
    // NOTICES / OPERATIONS — OperationsController.cs
    // ============================================================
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

    // ============================================================
    // PAYMENTS — PaymentsController.cs
    // ============================================================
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

    @POST("api/People/students/linked")
    suspend fun getLinkedStudents(
        @Header("Authorization") token: String,
        @Body request: EmptyRequest = EmptyRequest()
    ): Response<ApiResponse<List<StudentDto>>>

    @POST("api/People/students/create-with-parent")
    suspend fun createStudentWithParent(
        @Header("Authorization") token: String,
        @Body body: CreateStudentWithParentRequest
    ): Response<ApiResponse<StudentDto>>

    @POST("api/People/student/by-user")
    suspend fun getStudentIdByUserId(
        @Header("Authorization") token: String,
        @Body request: UserIdRequest
    ): Response<ApiResponse<Int?>>

    @POST("api/People/staff")
    suspend fun getStaff(
        @Header("Authorization") token: String,
        @Path("userId") userId: Int
    ): Response<ApiResponse<Int?>>

    @GET("api/People/staff")
    suspend fun getStaff(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<StaffDto>>>

    @GET("api/People/staff/by-user/{userId}")
    suspend fun getStaffIdByUserId(
        @Header("Authorization") token: String,
        @Path("userId") userId: Int
    ): Response<ApiResponse<Int?>>

    @GET("api/People/parents")
    suspend fun getParents(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<ParentDto>>>

    @GET("api/People/contacts")
    suspend fun getContacts(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<TeacherContactDto>>>

    // Locations & Media
    @POST("api/Operations/locations")
    suspend fun getLocations(
        @Header("Authorization") token: String,
        @Body request: ClassTeacherAssignmentRequest
    ): Response<ApiResponse<Unit>>

    // ============================================================
    // TRANSPORT — TransportController.cs
    // ============================================================
    @POST("api/Transport/routes")
    suspend fun getTransportRoutes(
        @Header("Authorization") token: String,
        @Body request: EmptyRequest = EmptyRequest()
    ): Response<ApiResponse<List<TransportRouteDto>>>
}