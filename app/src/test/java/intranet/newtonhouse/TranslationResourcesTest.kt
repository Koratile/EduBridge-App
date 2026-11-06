package intranet.newtonhouse

import intranet.newtonhouse.util.DbVocabulary
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test
import java.io.File

class TranslationResourcesTest {

    private val stringPattern = Regex("""<string name="([^"]+)"[^>]*>(.*?)</string>""", RegexOption.DOT_MATCHES_ALL)
    private val placeholderPattern = Regex("""%\d+\$[a-z]""")

    private fun stringsIn(folder: String): Map<String, String> =
        File("src/main/res/$folder").listFiles { file -> file.name.startsWith("strings") }!!
            .flatMap { stringPattern.findAll(it.readText()).toList() }
            .associate { it.groupValues[1] to it.groupValues[2] }

    @Test
    fun everyStringExistsInAllThreeLanguages() {
        val english = stringsIn("values").keys
        assertEquals(english, stringsIn("values-af").keys)
        assertEquals(english, stringsIn("values-zu").keys)
    }

    // A translation that drops a %1$s would lose the value, or crash if it changes the type.
    @Test
    fun translationsKeepTheSamePlaceholders() {
        val english = stringsIn("values")
        for (folder in listOf("values-af", "values-zu")) {
            for ((name, text) in stringsIn(folder)) {
                assertEquals(
                    "$folder/$name",
                    placeholderPattern.findAll(english.getValue(name)).map { it.value }.toSet(),
                    placeholderPattern.findAll(text).map { it.value }.toSet()
                )
            }
        }
    }

    @Test
    fun vocabulary_matchesTheValuesTheLiveApiReturns() {
        val valuesFromApi = listOf(
            "Academic", "Event", "General",
            "Admin", "HeadOfDepartment", "Teacher",
            "Accounting", "Afrikaans First Additional Language", "Business Studies",
            "Computer Applications Technology", "English Home Language", "Geography", "History",
            "Information Technology", "Life Sciences", "Mathematical Literacy", "Mathematics",
            "Physical Sciences",
            "Aftercare Indemnity & Consent", "Excursion Consent", "Medical Information",
            "POPIA Consent", "Pupil Release Form (Media Consent)",
            "School Policy Acknowledgement", "Transport Service Indemnity"
        )
        for (value in valuesFromApi) {
            assertNotNull(value, DbVocabulary.resourceFor(value))
        }
    }

    @Test
    fun vocabulary_ignoresCaseAndSpacing_butNotOtherText() {
        assertEquals(
            DbVocabulary.resourceFor("HeadOfDepartment"),
            DbVocabulary.resourceFor("Head of Department")
        )
        assertEquals(R.string.db_urgent, DbVocabulary.resourceFor("URGENT"))

        assertNull(DbVocabulary.resourceFor(null))
        assertNull(DbVocabulary.resourceFor("Annual sports day on the main field"))
    }
}
