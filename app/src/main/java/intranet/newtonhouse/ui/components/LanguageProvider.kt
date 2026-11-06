package intranet.newtonhouse.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalResources
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import intranet.newtonhouse.data.repository.TranslationRepo
import intranet.newtonhouse.util.LanguageHelper

@EntryPoint
@InstallIn(SingletonComponent::class)
interface TranslationEntryPoint {
    fun translationRepo(): TranslationRepo
}

@Composable
fun LanguageProvider(
    languageCode: String,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current

    val localizedContext = remember(languageCode, context) {
        LanguageHelper.createLocalizedContext(context, languageCode)
    }

    val translationRepo = remember(context) {
        EntryPointAccessors
            .fromApplication(context.applicationContext, TranslationEntryPoint::class.java)
            .translationRepo()
    }

    CompositionLocalProvider(
        LocalContext provides localizedContext,
        LocalResources provides localizedContext.resources,
        LocalConfiguration provides localizedContext.resources.configuration,
        LocalAppLanguage provides languageCode,
        LocalTranslationRepo provides translationRepo
    ) {
        content()
    }
}
