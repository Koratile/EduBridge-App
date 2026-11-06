package intranet.newtonhouse.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import intranet.newtonhouse.BuildConfig
import intranet.newtonhouse.data.remote.TranslatorApi
import intranet.newtonhouse.data.repository.TranslationRepo
import intranet.newtonhouse.util.OfflineCache
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object TranslationModule {

    private const val TRANSLATOR_URL = "https://api.cognitive.microsofttranslator.com/"

    // This client is deliberately separate from the one in NetworkModule. That one adds the
    // user's login token to every request and logs response bodies, and neither may happen here.
    fun createTranslatorApi(baseUrl: String, key: String, region: String): TranslatorApi {
        val client = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .header("Ocp-Apim-Subscription-Key", key)
                if (region.isNotBlank()) {
                    request.header("Ocp-Apim-Subscription-Region", region)
                }
                chain.proceed(request.build())
            }
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .build()

        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TranslatorApi::class.java)
    }

    @Provides
    @Singleton
    fun provideTranslationRepo(offlineCache: OfflineCache): TranslationRepo {
        val key = BuildConfig.AZURE_TRANSLATOR_KEY
        return TranslationRepo(
            api = createTranslatorApi(TRANSLATOR_URL, key, BuildConfig.AZURE_TRANSLATOR_REGION),
            store = offlineCache,
            isConfigured = key.isNotBlank()
        )
    }
}
