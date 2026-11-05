package intranet.newtonhouse.data.repository

import intranet.newtonhouse.data.remote.EduBridgeApi
import intranet.newtonhouse.data.remote.dto.InvoiceDto
import intranet.newtonhouse.data.remote.dto.StudentIdRequest
import intranet.newtonhouse.data.session.UserPreferences
import intranet.newtonhouse.util.Resource
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PaymentsRepo @Inject constructor(
    private val api: EduBridgeApi,
    private val prefs: UserPreferences
) {
    suspend fun getInvoices(studentId: Int): Resource<List<InvoiceDto>> {
        val token = prefs.getAccessToken() ?: return Resource.Error("Not logged in")
        return try {
            val response = api.getStudentInvoices(token, StudentIdRequest(studentId))
            val body = response.body()
            if (!response.isSuccessful || body?.success != true) {
                return Resource.Error(body?.message ?: "Failed to fetch invoices")
            }
            Resource.Success(body.data ?: emptyList())
        } catch (e: IOException) {
            Resource.Error("Offline — no cached invoices available", e)
        }
    }
}