package intranet.newtonhouse.ui.screens

import intranet.newtonhouse.ui.components.translated
import intranet.newtonhouse.R
import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import intranet.newtonhouse.data.remote.dto.CreateStudentWithParentRequest
import intranet.newtonhouse.ui.theme.*
import intranet.newtonhouse.ui.viewmodel.AdminViewModel
import java.time.LocalDate

@Composable
fun AdminScreen(
    viewModel: AdminViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    //Enrol Student fields
    var firstname by remember { mutableStateOf("") }
    var lastname by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var idNumber by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }              // yyyy-MM-dd
    var classId by remember { mutableStateOf("") }          // Int
    var gradeId by remember { mutableStateOf("") }          // Int?
    var parentFirstname by remember { mutableStateOf("") }
    var parentLastname by remember { mutableStateOf("") }
    var parentEmail by remember { mutableStateOf("") }
    var parentPhone by remember { mutableStateOf("") }
    var parentRelationship by remember { mutableStateOf("Guardian") }
    var parentAddressLine1 by remember { mutableStateOf("") }
    var parentSuburb by remember { mutableStateOf("") }
    var parentCity by remember { mutableStateOf("") }
    var parentProvince by remember { mutableStateOf("") }
    var parentPostalCode by remember { mutableStateOf("") }

    //Assign Class Teacher fields
    var staffId by remember { mutableStateOf("") }
    var assignClassId by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(stringResource(R.string.admin_console), fontWeight = FontWeight.Bold, fontSize = 18.sp, color = NewtonNavy)
        Spacer(modifier = Modifier.height(12.dp))

        // ── ENROL STUDENT ──
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(stringResource(R.string.ui_enrol_new_student), fontWeight = FontWeight.Bold, fontSize = 16.sp, color = NewtonNavy)
                Spacer(modifier = Modifier.height(12.dp))

                // Student
                AdminTextField(stringResource(R.string.ui_first_name), firstname, { firstname = it }, state.isEnrolling)
                AdminTextField(stringResource(R.string.ui_last_name), lastname, { lastname = it }, state.isEnrolling)
                AdminTextField(stringResource(R.string.ui_email), email, { email = it }, state.isEnrolling, KeyboardType.Email)
                AdminTextField(stringResource(R.string.ui_id_number), idNumber, { idNumber = it }, state.isEnrolling, KeyboardType.Number)
                AdminTextField(stringResource(R.string.ui_dob_lower), dob, { dob = it }, state.isEnrolling)
                AdminTextField(stringResource(R.string.ui_class_id), classId, { if (it.all(Char::isDigit)) classId = it }, state.isEnrolling, KeyboardType.Number)
                AdminTextField(stringResource(R.string.ui_grade_id_optional), gradeId, { if (it.all(Char::isDigit)) gradeId = it }, state.isEnrolling, KeyboardType.Number)

                Spacer(modifier = Modifier.height(12.dp))
                Text(stringResource(R.string.ui_parent_guardian), fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = NewtonNavy)
                Spacer(modifier = Modifier.height(8.dp))

                AdminTextField(stringResource(R.string.ui_parent_first_name), parentFirstname, { parentFirstname = it }, state.isEnrolling)
                AdminTextField(stringResource(R.string.ui_parent_last_name), parentLastname, { parentLastname = it }, state.isEnrolling)
                AdminTextField(stringResource(R.string.ui_parent_email), parentEmail, { parentEmail = it }, state.isEnrolling, KeyboardType.Email)
                AdminTextField(stringResource(R.string.ui_parent_phone), parentPhone, { parentPhone = it }, state.isEnrolling, KeyboardType.Phone)
                AdminTextField(stringResource(R.string.ui_relationship), parentRelationship, { parentRelationship = it }, state.isEnrolling)
                AdminTextField(stringResource(R.string.ui_address_line_1), parentAddressLine1, { parentAddressLine1 = it }, state.isEnrolling)
                AdminTextField(stringResource(R.string.ui_suburb), parentSuburb, { parentSuburb = it }, state.isEnrolling)
                AdminTextField(stringResource(R.string.ui_city), parentCity, { parentCity = it }, state.isEnrolling)
                AdminTextField(stringResource(R.string.ui_province), parentProvince, { parentProvince = it }, state.isEnrolling)
                AdminTextField(stringResource(R.string.ui_postal_code), parentPostalCode, { parentPostalCode = it }, state.isEnrolling, KeyboardType.Number)

                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = {
                        val request = CreateStudentWithParentRequest(
                            firstname = firstname.trim(),
                            lastname = lastname.trim(),
                            email = email.trim(),
                            password = "Student@123",
                            dob = dob.trim().ifBlank { "2010-01-01" },
                            enrolmentDate = LocalDate.now().toString(),
                            classID = classId.toIntOrNull() ?: 1,
                            gradeID = gradeId.toIntOrNull(),
                            idNumber = idNumber.trim().takeIf { it.isNotBlank() },
                            parentFirstname = parentFirstname.trim(),
                            parentLastname = parentLastname.trim(),
                            parentEmail = parentEmail.trim(),
                            parentPassword = "Parent@123",
                            parentPhone = parentPhone.trim(),
                            parentRelationship = parentRelationship.trim().ifBlank { "Guardian" },
                            parentAddressLine1 = parentAddressLine1.trim(),
                            parentAddressSuburb = parentSuburb.trim(),
                            parentAddressCity = parentCity.trim(),
                            parentAddressProvince = parentProvince.trim(),
                            parentAddressPostalCode = parentPostalCode.trim()
                        )
                        viewModel.enrolStudent(request)
                    },
                    enabled = !state.isEnrolling &&
                            firstname.isNotBlank() &&
                            lastname.isNotBlank() &&
                            email.isNotBlank() &&
                            parentEmail.isNotBlank() &&
                            parentFirstname.isNotBlank() &&
                            parentLastname.isNotBlank() &&
                            parentPhone.isNotBlank() &&
                            parentAddressLine1.isNotBlank() &&
                            parentSuburb.isNotBlank() &&
                            parentCity.isNotBlank() &&
                            parentProvince.isNotBlank() &&
                            parentPostalCode.isNotBlank() &&
                            classId.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = NewtonNavy),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (state.isEnrolling) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text(stringResource(R.string.ui_enrol_assign_subjects))
                    }
                }

                state.enrolFeedback?.let {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(translated(it), color = NewtonGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ── ASSIGN CLASS TEACHER ──
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(stringResource(R.string.ui_assign_class_teacher), fontWeight = FontWeight.Bold, fontSize = 16.sp, color = NewtonNavy)
                Spacer(modifier = Modifier.height(12.dp))

                AdminTextField(stringResource(R.string.ui_staff_id), staffId, { if (it.all(Char::isDigit)) staffId = it }, state.isAssigning, KeyboardType.Number)
                AdminTextField(stringResource(R.string.ui_class_id), assignClassId, { if (it.all(Char::isDigit)) assignClassId = it }, state.isAssigning, KeyboardType.Number)

                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = {
                        val sid = staffId.toIntOrNull() ?: return@Button
                        val cid = assignClassId.toIntOrNull() ?: return@Button
                        viewModel.assignClassTeacher(sid, cid)
                    },
                    enabled = !state.isAssigning &&
                            staffId.isNotBlank() &&
                            assignClassId.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = NewtonTealPrimary),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (state.isAssigning) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text(stringResource(R.string.ui_assign_class_teacher))
                    }
                }

                state.assignFeedback?.let {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(translated(it), color = NewtonGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        // ── GLOBAL ERROR ──
        state.error?.let {
            Spacer(modifier = Modifier.height(12.dp))
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
                Text(
                    translated(it),
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(12.dp),
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun AdminTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    enabled: Boolean,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        enabled = enabled,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    )
}
