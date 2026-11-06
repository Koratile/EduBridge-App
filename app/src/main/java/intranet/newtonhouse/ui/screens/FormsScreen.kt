package intranet.newtonhouse.ui.screens

import intranet.newtonhouse.ui.components.dbLabel
import intranet.newtonhouse.ui.components.translated
import intranet.newtonhouse.R
import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import intranet.newtonhouse.data.remote.dto.ConsentCurrentDto
import intranet.newtonhouse.ui.theme.*
import intranet.newtonhouse.ui.viewmodel.FormsViewModel

@Composable
fun FormsScreen(
    studentId: Int,
    viewModel: FormsViewModel = hiltViewModel()
) {
    val consents by viewModel.consents.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val statusMessage by viewModel.statusMessage.collectAsState()

    LaunchedEffect(studentId) {
        viewModel.loadConsents(studentId)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text(
                stringResource(R.string.ui_consent_forms),
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = WebCharcoalText
            )
            Text(
                stringResource(R.string.ui_consent_subtitle),
                fontSize = 12.sp,
                color = WebSlateIcon
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        if (isLoading) {
            item { LinearProgressIndicator(color = WebTealBrand, modifier = Modifier.fillMaxWidth()) }
        }

        if (error != null) {
            item {
                Surface(color = Color(0xFFFEF2F2), shape = RoundedCornerShape(8.dp)) {
                    Text(
                        text = translated(error),
                        color = NewtonRed,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }

        if (statusMessage != null) {
            item {
                Surface(color = Color(0xFFE5F4F7), shape = RoundedCornerShape(8.dp)) {
                    Text(
                        text = translated(statusMessage),
                        color = WebTealBrand,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }

        items(consents) { form ->
            ConsentCard(
                form = form,
                onSign = { viewModel.signConsent(studentId, form.consentTypeID) }
            )
        }

        if (!isLoading && consents.isEmpty() && error == null) {
            item {
                Text(
                    stringResource(R.string.ui_no_consent_forms),
                    color = WebSlateIcon,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

@Composable
private fun ConsentCard(
    form: ConsentCurrentDto,
    onSign: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, WebDivider),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        dbLabel(form.consentName),
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = WebCharcoalText
                    )
                    Text(
                        stringResource(R.string.ui_code_value, form.consentCode),
                        fontSize = 12.sp,
                        color = WebSlateIcon
                    )
                }
                Surface(
                    color = if (form.isSigned == true) Color(0xFFECFDF5) else Color(0xFFFEF3C7),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = if (form.isSigned == true) stringResource(R.string.ui_signed) else stringResource(R.string.db_status_pending),
                        color = if (form.isSigned == true) NewtonGreen else NewtonAmber,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.ui_required_value, if (form.isRequired) stringResource(R.string.ui_yes) else stringResource(R.string.ui_no)),
                fontSize = 12.sp,
                color = WebSlateIcon
            )

            if (form.isSigned != true) {
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = onSign,
                    colors = ButtonDefaults.buttonColors(containerColor = WebTealBrand),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(R.string.ui_sign_form), fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}