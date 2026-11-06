package intranet.newtonhouse.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import intranet.newtonhouse.data.remote.dto.*
import intranet.newtonhouse.ui.theme.WebCharcoalText
import intranet.newtonhouse.ui.theme.WebDivider
import intranet.newtonhouse.ui.theme.WebSlateIcon
import intranet.newtonhouse.ui.theme.WebTealBrand
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import intranet.newtonhouse.ui.viewmodel.StaffDirectoryViewModel

@Composable
fun StaffDirectoryScreen(
    viewModel: StaffDirectoryViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadStaff()
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        if (state.isLoading) {
            item { LinearProgressIndicator(color = WebTealBrand, modifier = Modifier.fillMaxWidth()) }
        }

        if (state.error != null) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
                    Text(
                        text = state.error!!,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(12.dp),
                        fontSize = 13.sp
                    )
                }
            }
        }

        if (!state.isLoading && state.error == null && state.staff.isEmpty()) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Box(modifier = Modifier.padding(24.dp).fillMaxWidth()) {
                        Text("No staff members found.", fontSize = 13.sp, color = WebSlateIcon)
                    }
                }
            }
        }

        items(state.staff) { member ->
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, WebDivider),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        member.fullName,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = WebCharcoalText
                    )
                    Text(
                        "Role: ${member.role}",
                        fontSize = 12.sp,
                        color = WebTealBrand
                    )
                    Text(
                        "Email: ${member.email} • Tel: ${member.phone}",
                        fontSize = 12.sp,
                        color = WebSlateIcon
                    )
                }
            }
        }
    }
}
