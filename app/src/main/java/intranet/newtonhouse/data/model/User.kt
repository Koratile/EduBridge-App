package intranet.newtonhouse.data.model

import intranet.newtonhouse.data.Role

data class User(
    val id: String,
    val name: String,
    val email: String,
    val role: Role,
    val language: String = "en"
)