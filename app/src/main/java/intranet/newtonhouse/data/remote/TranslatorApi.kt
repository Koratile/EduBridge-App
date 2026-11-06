package intranet.newtonhouse.data.remote

import com.google.gson.annotations.SerializedName
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query

// Azure AI Translator, Text Translation v3.
interface TranslatorApi {

    // The language is detected per text, so a notice a teacher wrote in Afrikaans is not
    // treated as English. English is only the fallback when detection is unsure.
    @POST("translate?api-version=3.0&suggestedFrom=en")
    suspend fun translate(
        @Query("to") targetLanguage: String,
        @Body texts: List<TranslateRequestText>
    ): List<TranslateResult>
}

data class TranslateRequestText(
    @SerializedName("Text") val text: String
)

data class TranslateResult(
    @SerializedName("translations") val translations: List<TranslatedText>
)

data class TranslatedText(
    @SerializedName("text") val text: String,
    @SerializedName("to") val to: String
)
