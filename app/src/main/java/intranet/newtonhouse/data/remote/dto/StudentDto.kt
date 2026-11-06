package intranet.newtownhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

data class StudentDto(
    @SerializedName("studentID")      val studentID: Int,
    @SerializedName("userID")         val userID: Int,
    @SerializedName("studentNumber")  val studentNumber: String?,
    @SerializedName("firstname")      val firstname: String?,
    @SerializedName("lastname")       val lastname: String?,
    @SerializedName("fullname")       val fullname: String?,
    @SerializedName("email")          val email: String?,
    @SerializedName("classID")        val classID: Int,
    @SerializedName("classSymbol")    val classSymbol: String?,
    @SerializedName("gradeID")        val gradeID: Int,
    @SerializedName("gradeLevel")     val gradeLevel: String?,
    @SerializedName("classTeacher")   val classTeacher: String?,
    @SerializedName("dob")            val dob: String?,
    @SerializedName("enrolmentDate")  val enrolmentDate: String?,
    @SerializedName("idNumber")       val idNumber: String?,
    @SerializedName("gender")         val gender: String?,
    @SerializedName("ethnicity")      val ethnicity: String?,
    @SerializedName("homeLanguage")   val homeLanguage: String?,
    @SerializedName("medicalAlert")   val medicalAlert: String?,
    @SerializedName("emergencyName")  val emergencyName: String?,
    @SerializedName("emergencyPhone") val emergencyPhone: String?,
    @SerializedName("wellnessFlag")   val wellnessFlag: Boolean = false,
    @SerializedName("isActive")       val isActive: Boolean = true,
    @SerializedName("attendanceRate") val attendanceRate: Double? = null,
    @SerializedName("age")            val age: Int? = null
)