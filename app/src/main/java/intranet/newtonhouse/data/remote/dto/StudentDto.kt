package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

// From PeopleController.GetStudents
data class StudentDto(
    @SerializedName("studentID")     val studentID: Int,
    @SerializedName("studentNumber") val studentNumber: String,
    @SerializedName("userID")        val userID: Int,
    @SerializedName("fullname")      val fullname: String,
    @SerializedName("email")         val email: String?,
    @SerializedName("classID")       val classID: Int,
    @SerializedName("classSymbol")   val classSymbol: String?,
    @SerializedName("gradeID")       val gradeID: Int,
    @SerializedName("gradeLevel")    val gradeLevel: String?,
    @SerializedName("isActive")      val isActive: Boolean
)