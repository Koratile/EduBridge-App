package intranet.newtownhouse.data.model

data class Mark(
    val id: Int,
    val studentId: String,
    val subject: String,
    val score: Int,
    val term: String
)