package intranet.newtonhouse.data.remote

import intranet.newtonhouse.data.remote.dto.*
import retrofit2.Response
<<<<<<< Updated upstream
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

    // Payments
    @POST("api/Payments/student/invoices")
    suspend fun getStudentInvoices(
        @Header("Authorization") token: String,
        @Body request: StudentIdRequest
    ): Response<ApiResponse<List<InvoiceDto>>>

    // People
    @POST("api/People/student/by-user")
=======
import retrofit2.http.*

interface EduBridgeApi {

    // ═══════════════════════════════════════════════════════════
    // AUTH
    // ═══════════════════════════════════════════════════════════
    @POST("api/Auth/login")
    suspend fun login(
        @Body body: LoginRequest
    ): Response<ApiResponse<LoginResponse>>

    @POST("api/Auth/register/parent")
    suspend fun registerParent(
        @Body body: RegisterParentRequest
    ): Response<ApiResponse<Unit>>

    // ═══════════════════════════════════════════════════════════
    // PEOPLE
    // ═══════════════════════════════════════════════════════════
    @GET("api/People/students")
    suspend fun getStudents(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<StudentDto>>>

    @GET("api/People/students/{id}")
    suspend fun getStudent(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<ApiResponse<StudentDto>>

    @GET("api/People/students/by-user/{userId}")
>>>>>>> Stashed changes
    suspend fun getStudentIdByUserId(
        @Header("Authorization") token: String,
        @Path("userId") userId: Int
    ): Response<ApiResponse<Int?>>

<<<<<<< Updated upstream
    @POST("api/People/students")
    suspend fun getStudents(
        @Header("Authorization") token: String,
        @Body request: EmptyRequest = EmptyRequest()
    ): Response<ApiResponse<List<StudentDto>>>

    @POST("api/People/staff")
    suspend fun getStaff(
=======
    @GET("api/People/students/by-parent-user/{userId}")
    suspend fun getFirstChildIdByParentUserId(
>>>>>>> Stashed changes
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

<<<<<<< Updated upstream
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
=======
    // ═══════════════════════════════════════════════════════════
    // ACADEMIC
    // ═══════════════════════════════════════════════════════════
    @GET("api/Academic/overview")
    suspend fun getAcademicOverview(
        @Header("Authorization") token: String,
        @Query("studentId") studentId: Int
    ): Response<ApiResponse<AcademicOverviewDto>>

    @GET("api/Academic/teacher/{teacherUserId}/students")
    suspend fun getTeacherStudents(
        @Header("Authorization") token: String,
        @Path("teacherUserId") teacherUserId: Int
    ): Response<ApiResponse<List<TeacherStudentDto>>>

    @GET("api/Academic/subjects")
    suspend fun getSubjects(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<SubjectDto>>>

    @GET("api/Academic/grades")
    suspend fun getGrades(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<GradeDto>>>

    @GET("api/Academic/assessment-types")
    suspend fun getAssessmentTypes(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<AssessmentTypeDto>>>

    @GET("api/Academic/assessments")
    suspend fun getAssessments(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<AssessmentDto>>>

    @POST("api/Academic/assessments")
    suspend fun createAssessment(
        @Header("Authorization") token: String,
        @Body body: CreateAssessmentDto
    ): Response<ApiResponse<AssessmentDto>>

    @GET("api/Academic/assessments/{assessmentId}/mark-entry")
    suspend fun getMarkEntry(
        @Header("Authorization") token: String,
        @Path("assessmentId") assessmentId: Int
    ): Response<ApiResponse<Any>>

    @POST("api/Academic/assessments/{assessmentId}/marks")
    suspend fun saveMarks(
        @Header("Authorization") token: String,
        @Path("assessmentId") assessmentId: Int,
        @Body body: MarkEntryRequestDto
    ): Response<ApiResponse<Any>>

    @POST("api/Academic/assessments/{assessmentId}/approve")
    suspend fun approveMarks(
        @Header("Authorization") token: String,
        @Path("assessmentId") assessmentId: Int
    ): Response<ApiResponse<Any>>

    @GET("api/Academic/student/{studentId}/assessments")
    suspend fun getStudentAssessments(
        @Header("Authorization") token: String,
        @Path("studentId") studentId: Int
    ): Response<ApiResponse<List<AssessmentItemDto>>>

    @GET("api/Academic/student/{studentId}/marks")
    suspend fun getStudentMarks(
        @Header("Authorization") token: String,
        @Path("studentId") studentId: Int
    ): Response<ApiResponse<List<MarkRecordDto>>>

    @GET("api/Academic/student/{studentId}/subjects")
    suspend fun getStudentSubjects(
        @Header("Authorization") token: String,
        @Path("studentId") studentId: Int
    ): Response<ApiResponse<List<SubjectSummaryDto>>>

    @GET("api/Academic/student/{studentId}/teachers")
    suspend fun getStudentTeachers(
        @Header("Authorization") token: String,
        @Path("studentId") studentId: Int
    ): Response<ApiResponse<List<TeacherSummaryDto>>>

    @GET("api/Academic/student/{studentId}/trends")
    suspend fun getStudentTrends(
        @Header("Authorization") token: String,
        @Path("studentId") studentId: Int
    ): Response<ApiResponse<List<AcademicTrendPointDto>>>

    @GET("api/Academic/student/{studentId}/report-cards")
    suspend fun getStudentReportCards(
        @Header("Authorization") token: String,
        @Path("studentId") studentId: Int
    ): Response<ApiResponse<List<ReportCardSummaryDto>>>

    @GET("api/Academic/student/{studentId}/comments")
    suspend fun getStudentComments(
        @Header("Authorization") token: String,
        @Path("studentId") studentId: Int
    ): Response<ApiResponse<List<TeacherCommentSummaryDto>>>

    @GET("api/Academic/student/{studentId}/support")
    suspend fun getStudentSupport(
        @Header("Authorization") token: String,
        @Path("studentId") studentId: Int
    ): Response<ApiResponse<List<LearningSupportUpdateDto>>>

    @GET("api/Academic/report-cards/{reportCardId}/download")
    suspend fun downloadReportCard(
        @Header("Authorization") token: String,
        @Path("reportCardId") reportCardId: Int
    ): Response<okhttp3.ResponseBody>

    @GET("api/Academic/timetables/grade/{gradeId}")
    suspend fun getTimetableByGrade(
        @Header("Authorization") token: String,
        @Path("gradeId") gradeId: Int
    ): Response<ApiResponse<List<TimetableDto>>>

    @POST("api/Academic/timetables")
    suspend fun createTimetable(
        @Header("Authorization") token: String,
        @Body body: CreateTimetableDto
    ): Response<ApiResponse<Any>>

    // ═══════════════════════════════════════════════════════════
    // ADMIN
    // ═══════════════════════════════════════════════════════════
    @POST("api/Admin/students")
    suspend fun createStudent(
        @Header("Authorization") token: String,
        @Body body: CreateStudentDto
    ): Response<ApiResponse<Boolean>>

    @POST("api/Admin/students/with-parent")
    suspend fun createStudentWithParent(
        @Header("Authorization") token: String,
        @Body body: CreateStudentWithParentDto
    ): Response<ApiResponse<Boolean>>

    @POST("api/Admin/allocations/teacher")
    suspend fun allocateTeacher(
        @Header("Authorization") token: String,
        @Body body: TeacherAllocationDto
    ): Response<ApiResponse<Boolean>>

    @POST("api/Admin/allocations/subjects")
    suspend fun assignSubjects(
        @Header("Authorization") token: String,
        @Body body: StudentSubjectSelectionDto
    ): Response<ApiResponse<Boolean>>

    @POST("api/Admin/allocations/class-teacher")
    suspend fun assignClassTeacher(
        @Header("Authorization") token: String,
        @Body body: ClassTeacherAssignmentDto
    ): Response<ApiResponse<Boolean>>

    // ═══════════════════════════════════════════════════════════
    // OPERATIONS — notices, events, media
    // ═══════════════════════════════════════════════════════════
    @GET("api/Operations/notices")
    suspend fun getNotices(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<NoticeDto>>>

    @POST("api/Operations/notices")
    suspend fun createNotice(
        @Header("Authorization") token: String,
        @Body body: CreateNoticeDto
    ): Response<ApiResponse<Any>>

    @GET("api/Operations/notices/{id}")
    suspend fun getNotice(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<ApiResponse<NoticeDto>>

    @PUT("api/Operations/notices/{id}")
    suspend fun updateNotice(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body body: UpdateNoticeDto
    ): Response<ApiResponse<Any>>

    @DELETE("api/Operations/notices/{id}")
    suspend fun deleteNotice(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<ApiResponse<Any>>

    @GET("api/Operations/events")
    suspend fun getEvents(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<EventDto>>>

    @POST("api/Operations/events")
    suspend fun createEvent(
        @Header("Authorization") token: String,
        @Body body: CreateEventDto
    ): Response<ApiResponse<EventDto>>

    @GET("api/Operations")
    suspend fun getMedia(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<MediaDto>>>

    @GET("api/Operations/type/{mediaType}")
    suspend fun getMediaByType(
        @Header("Authorization") token: String,
        @Path("mediaType") mediaType: String
    ): Response<ApiResponse<List<MediaDto>>>

    @GET("api/Operations/locations")
    suspend fun getLocations(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<LocationDto>>>

    // ═══════════════════════════════════════════════════════════
    // CONSENT
    // ═══════════════════════════════════════════════════════════
    @GET("api/Consent/student/{studentId}")
    suspend fun getStudentConsents(
        @Header("Authorization") token: String,
        @Path("studentId") studentId: Int
    ): Response<ApiResponse<List<ConsentCurrentDto>>>

    @GET("api/Consent/{consentId}")
    suspend fun getConsent(
        @Header("Authorization") token: String,
        @Path("consentId") consentId: Int
    ): Response<ApiResponse<ConsentDto>>

    @POST("api/Consent/sign")
    suspend fun signConsent(
        @Header("Authorization") token: String,
        @Body body: SignConsentRequest
    ): Response<ApiResponse<ConsentReceiptDto>>

    @GET("api/Consent/type-by-code/{code}")
    suspend fun getConsentTypeByCode(
        @Path("code") code: String
    ): Response<ApiResponse<Int>>

    // ═══════════════════════════════════════════════════════════
    // PAYMENTS
    // ═══════════════════════════════════════════════════════════
    @GET("api/Payments/invoices")
    suspend fun getAllInvoices(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<InvoiceDto>>>

    @GET("api/Payments/student/{studentId}/invoices")
    suspend fun getStudentInvoices(
        @Header("Authorization") token: String,
        @Path("studentId") studentId: Int
    ): Response<ApiResponse<List<InvoiceDto>>>

    @POST("api/Payments/invoices")
    suspend fun createInvoice(
        @Header("Authorization") token: String,
        @Body body: CreateInvoiceDto
    ): Response<ApiResponse<Any>>

    @POST("api/Payments/{paymentId}/verify")
    suspend fun verifyPayment(
        @Header("Authorization") token: String,
        @Path("paymentId") paymentId: Int
    ): Response<ApiResponse<Any>>

    @GET("api/Payments/history/{invoiceId}")
    suspend fun getPaymentHistory(
        @Header("Authorization") token: String,
        @Path("invoiceId") invoiceId: Int
    ): Response<ApiResponse<List<PaymentHistoryDto>>>

    // ═══════════════════════════════════════════════════════════
    // TRANSPORT
    // ═══════════════════════════════════════════════════════════
    @GET("api/Transport/routes")
    suspend fun getTransportRoutes(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<TransportRouteDto>>>

    // ═══════════════════════════════════════════════════════════
    // LOCATIONS (standalone)
    // ═══════════════════════════════════════════════════════════
    @GET("api/Locations")
    suspend fun getLocationsStandalone(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<LocationDto>>>

    // ═══════════════════════════════════════════════════════════
    // WELLNESS
    // ═══════════════════════════════════════════════════════════
    @GET("api/Wellness/student/{studentId}/support")
    suspend fun getWellnessSupport(
        @Header("Authorization") token: String,
        @Path("studentId") studentId: Int
    ): Response<ApiResponse<List<LearningSupportUpdateDto>>>

    @POST("api/Wellness/student/{studentId}/support")
    suspend fun addWellnessSupport(
        @Header("Authorization") token: String,
        @Path("studentId") studentId: Int,
        @Body body: CreateLearningSupportUpdateDto
    ): Response<ApiResponse<Any>>

    @GET("api/Wellness/incidents/open")
    suspend fun getOpenIncidents(
        @Header("Authorization") token: String
    ): Response<ApiResponse<Any>>

    // ═══════════════════════════════════════════════════════════
    // CHATBOT
    // ═══════════════════════════════════════════════════════════
    @POST("api/Chatbot")
    suspend fun askChatbot(
        @Header("Authorization") token: String,
        @Body body: ChatbotRequestDto
    ): Response<ApiResponse<ChatbotResponseDto>>
>>>>>>> Stashed changes
}