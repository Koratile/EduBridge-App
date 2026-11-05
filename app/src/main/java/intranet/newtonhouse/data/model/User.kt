package intranet.newtonhouse.data.model


data class User(
    val id: Int,
    val name: String,
    val email: String,
    val role: Role,
    val language: String = "en"
) {
    annotation class studentId
}