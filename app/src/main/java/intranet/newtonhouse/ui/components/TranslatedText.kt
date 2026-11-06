package intranet.newtonhouse.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.res.stringResource
import intranet.newtonhouse.R
import intranet.newtonhouse.data.remote.model.Role
import intranet.newtonhouse.data.repository.TranslationRepo
import intranet.newtonhouse.util.DbVocabulary
import intranet.newtonhouse.util.LanguageHelper

val LocalAppLanguage = staticCompositionLocalOf { LanguageHelper.ENGLISH }
val LocalTranslationRepo = staticCompositionLocalOf<TranslationRepo?> { null }

/**
 * For free text written by staff: notice bodies, event titles, assessment names.
 * Shows the original straight away and swaps in the translation when it arrives.
 *
 * Never use this for names, emails, phone numbers or addresses. Those must not be changed,
 * and anything passed here is sent to Azure.
 */
@Composable
fun translated(text: String?): String {
    val original = text.orEmpty()
    val language = LocalAppLanguage.current
    val repo = LocalTranslationRepo.current

    if (repo == null || language == LanguageHelper.ENGLISH || original.isBlank()) {
        return original
    }

    var shown by remember(original, language) {
        mutableStateOf(repo.cached(original, language) ?: original)
    }
    LaunchedEffect(original, language) {
        shown = repo.translate(original, language)
    }
    return shown
}

/**
 * For fixed values from the API, such as subjects and notice types. Uses our own translation
 * when there is one. Only use the result for display: compare and filter on the original value.
 */
@Composable
fun dbLabel(value: String?): String {
    val resource = DbVocabulary.resourceFor(value)
    return if (resource != null) stringResource(resource) else translated(value)
}

@Composable
fun roleLabel(role: Role): String = stringResource(
    when (role) {
        Role.ADMIN -> R.string.role_admin
        Role.TEACHER -> R.string.role_teacher
        Role.HEAD_OF_DEPARTMENT -> R.string.db_role_head_of_department
        Role.PARENT -> R.string.role_parent
        Role.STUDENT -> R.string.role_student
        Role.UNKNOWN -> R.string.ui_unknown
    }
)
