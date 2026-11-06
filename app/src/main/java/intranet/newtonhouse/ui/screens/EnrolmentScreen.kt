package intranet.newtonhouse.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import intranet.newtonhouse.data.remote.dto.CreateStudentWithParentRequest
import intranet.newtonhouse.ui.viewmodel.AdminViewModel

@Composable
fun EnrolmentScreen(
    onSuccess: () -> Unit,
    onBack: () -> Unit,
    viewModel: AdminViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    // Form State
    var firstname by remember { mutableStateOf("") }
    var lastname by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("2010-01-01") }
    var classID by remember { mutableStateOf("1") }
    var parentFirstname by remember { mutableStateOf("") }
    var parentLastname by remember { mutableStateOf("") }
    var parentEmail by remember { mutableStateOf("") }
    var parentPhone by remember { mutableStateOf("") }
    var parentAddress by remember { mutableStateOf("123 Main St") }

    // Handle success navigation
    LaunchedEffect(state.enrolFeedback) {
        if (state.enrolFeedback != null) {
            kotlinx.coroutines.delay(1500)
            viewModel.resetFeedback()
            onSuccess()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Enrol New Student") },
                navigationIcon = {
                    IconButton(onClick = {
                        viewModel.resetFeedback()
                        onBack()
                    }) {
                        Icon(
                            imageVector = androidx.compose.material.icons.Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // --- STUDENT DETAILS ---
            Text("Student Details", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            OutlinedTextField(value = firstname, onValueChange = { firstname = it }, label = { Text("First Name") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = lastname, onValueChange = { lastname = it }, label = { Text("Last Name") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Student Email") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = dob, onValueChange = { dob = it }, label = { Text("Date of Birth (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = classID, onValueChange = { classID = it }, label = { Text("Class ID") }, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))

            Spacer(modifier = Modifier.height(16.dp))

            // --- PARENT DETAILS ---
            Text("Parent / Guardian Details", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            OutlinedTextField(value = parentFirstname, onValueChange = { parentFirstname = it }, label = { Text("Parent First Name") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = parentLastname, onValueChange = { parentLastname = it }, label = { Text("Parent Last Name") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = parentEmail, onValueChange = { parentEmail = it }, label = { Text("Parent Email") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = parentPhone, onValueChange = { parentPhone = it }, label = { Text("Parent Phone") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = parentAddress, onValueChange = { parentAddress = it }, label = { Text("Home Address") }, modifier = Modifier.fillMaxWidth())

            Spacer(modifier = Modifier.height(24.dp))

            // --- FEEDBACK ---
            if (state.enrolFeedback != null) {
                Text(state.enrolFeedback!!, color = MaterialTheme.colorScheme.primary, modifier = Modifier.align(Alignment.CenterHorizontally))
            }
            if (state.error != null) {
                Text(state.error!!, color = MaterialTheme.colorScheme.error, modifier = Modifier.align(Alignment.CenterHorizontally))
            }

            // --- SUBMIT ---
            if (state.isEnrolling) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            } else {
                Button(
                    onClick = {
                        val request = CreateStudentWithParentRequest(
                            firstname = firstname,
                            lastname = lastname,
                            email = email,
                            password = "Student@123",
                            dob = dob,
                            enrolmentDate = "2026-01-15",
                            classID = classID.toIntOrNull() ?: 1,
                            parentFirstname = parentFirstname,
                            parentLastname = parentLastname,
                            parentEmail = parentEmail,
                            parentPhone = parentPhone,
                            parentAddressLine1 = parentAddress,
                            parentAddressSuburb = "Suburb",
                            parentAddressCity = "City",
                            parentAddressProvince = "Province",
                            parentAddressPostalCode = "1234"
                        )
                        viewModel.enrolStudent(request)
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp)
                ) {
                    Text("Enrol Student & Parent", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}