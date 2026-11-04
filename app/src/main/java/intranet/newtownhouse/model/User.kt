package intranet.newtownhouse.data.model

import intranet.newtownhouse.data.Role

data class User(
    val id: String,
    val name: String,
    val email: String,
    val role: Role,
    val language: String = "en"
)