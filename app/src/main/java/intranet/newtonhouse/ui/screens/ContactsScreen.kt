package intranet.newtonhouse.ui.screens

import intranet.newtonhouse.ui.components.dbLabel
import intranet.newtonhouse.ui.components.translated
import intranet.newtonhouse.R
import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import intranet.newtonhouse.ui.viewmodel.StaffDirectoryViewModel
import intranet.newtonhouse.ui.viewmodel.StaffUi

@Composable
fun ContactsScreen(
    viewModel: StaffDirectoryViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    // Load the data when the screen first opens
    androidx.compose.runtime.LaunchedEffect(Unit) {
        viewModel.loadStaff()
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = stringResource(R.string.staff_directory),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))

        if (state.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (state.error != null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(stringResource(R.string.ui_error_value, translated(state.error)), color = MaterialTheme.colorScheme.error)
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = { viewModel.loadStaff() }) {
                        Text(stringResource(R.string.action_retry))
                    }
                }
            }
        } else if (state.staff.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(stringResource(R.string.ui_no_contacts))
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(state.staff) { staff ->
                    ContactCard(staff)
                }
            }
        }
    }
}

@Composable
fun ContactCard(staff: StaffUi) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = staff.fullName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = dbLabel(staff.role),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text("✉️ ${staff.email}", style = MaterialTheme.typography.bodyMedium)
            Text("📞 ${staff.phone}", style = MaterialTheme.typography.bodyMedium)

            if (staff.subjectsTaught.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "📚 " + stringResource(R.string.ui_subjects_value, staff.subjectsTaught.map { dbLabel(it) }.joinToString(", ")),
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium
                )
            }

            if (staff.classTeacherOf.isNotEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "🏫 " + stringResource(R.string.ui_class_teacher_value, staff.classTeacherOf.joinToString(", ")),
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}