package intranet.newtonhouse.util

import androidx.annotation.StringRes
import intranet.newtonhouse.R

/**
 * Fixed values the API returns, such as subjects, roles and notice types, matched to translations
 * in the string resources. These short labels translate badly by machine without context, and
 * this way they also work offline and cost nothing.
 *
 * Anything missing here falls back to machine translation, so add new values as they appear.
 */
object DbVocabulary {

    private val labels: Map<String, Int> = listOf(
        // Notice types and filters
        "All" to R.string.db_all,
        "General" to R.string.db_general,
        "Academic" to R.string.db_academic,
        "Urgent" to R.string.db_urgent,
        "Event" to R.string.db_event,

        // Roles
        "Admin" to R.string.role_admin,
        "Teacher" to R.string.role_teacher,
        "HeadOfDepartment" to R.string.db_role_head_of_department,
        "Parent" to R.string.role_parent,
        "Student" to R.string.role_student,

        // Subjects
        "Accounting" to R.string.db_subject_accounting,
        "Afrikaans First Additional Language" to R.string.db_subject_afrikaans_fal,
        "Business Studies" to R.string.db_subject_business_studies,
        "Computer Applications Technology" to R.string.db_subject_cat,
        "English Home Language" to R.string.db_subject_english_hl,
        "Geography" to R.string.db_subject_geography,
        "History" to R.string.db_subject_history,
        "Information Technology" to R.string.db_subject_it,
        "Life Sciences" to R.string.db_subject_life_sciences,
        "Mathematical Literacy" to R.string.db_subject_maths_literacy,
        "Mathematics" to R.string.db_subject_mathematics,
        "Physical Sciences" to R.string.db_subject_physical_sciences,

        // Assessment types and terms
        "Test" to R.string.db_assessment_test,
        "Exam" to R.string.db_assessment_exam,
        "Assignment" to R.string.db_assessment_assignment,
        "Project" to R.string.db_assessment_project,
        "Term 1" to R.string.results_filter_term1,
        "Term 2" to R.string.results_filter_term2,
        "Term 3" to R.string.results_filter_term3,

        // Invoice statuses
        "Paid" to R.string.db_status_paid,
        "Unpaid" to R.string.db_status_unpaid,
        "Pending" to R.string.db_status_pending,
        "Overdue" to R.string.db_status_overdue,

        // Consent forms
        "Aftercare Indemnity & Consent" to R.string.db_consent_aftercare,
        "Excursion Consent" to R.string.db_consent_excursion,
        "Medical Information" to R.string.db_consent_medical,
        "POPIA Consent" to R.string.db_consent_popia,
        "Pupil Release Form (Media Consent)" to R.string.db_consent_media,
        "School Policy Acknowledgement" to R.string.db_consent_school_policy,
        "Transport Service Indemnity" to R.string.db_consent_transport,

        // The app's own errors that are shown while offline, when machine translation can't run
        "Not logged in" to R.string.error_not_logged_in,
        "Cannot reach server. Check connection." to R.string.error_network_unavailable,
        "No internet connection" to R.string.error_network_unavailable
    ).associate { (value, resource) -> normalise(value) to resource }

    @StringRes
    fun resourceFor(value: String?): Int? = value?.let { labels[normalise(it)] }

    // The API isn't consistent, so "HeadOfDepartment" must match "Head of Department".
    private fun normalise(value: String): String =
        value.filter { it.isLetterOrDigit() }.lowercase()
}
