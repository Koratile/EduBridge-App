package intranet.newtonhouse.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.nhsentranet.R
import intranet.newtonhouse.data.model.User
import intranet.newtonhouse.util.BiometricHelper
import intranet.newtonhouse.ui.theme.*
import intranet.newtonhouse.ui.viewmodel.AuthUiState
import intranet.newtonhouse.ui.viewmodel.AuthViewModel

@JvmOverloads
@Composable
fun LoginScreen(
    onLoginSuccess: (User) -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    val state by viewModel.state.collectAsState()

    val context = LocalContext.current
    val canUseBiometricLogin by viewModel.canUseBiometricLogin.collectAsState()
    var biometricError by remember { mutableStateOf<String?>(null) }

    val biometricTitle = stringResource(R.string.biometric_title)
    val biometricSubtitle = stringResource(R.string.biometric_prompt)
    val biometricCancelText = stringResource(R.string.biometric_use_password)

    fun startBiometricLogin() {
        val activity = BiometricHelper.getActivity(context)
        if (activity == null) {
            return
        }

        biometricError = null

        BiometricHelper.showBiometricPrompt(
            activity = activity,
            title = biometricTitle,
            subtitle = biometricSubtitle,
            cancelText = biometricCancelText,
            onSuccess = {
                viewModel.loginWithBiometrics()
            },
            onError = { message ->
                biometricError = message
            }
        )
    }

    // Navigate away when login succeeds
    LaunchedEffect(state) {
        val s = state
        if (s is AuthUiState.Success) {
            onLoginSuccess(s.user)
            viewModel.clearState()
        }
    }

    LaunchedEffect(Unit) {
        viewModel.checkBiometricLogin()
    }

    LaunchedEffect(canUseBiometricLogin) {
        if (canUseBiometricLogin && BiometricHelper.isBiometricAvailable(context)) {
            startBiometricLogin()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WebPageBg)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 420.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(24.dp)) {

                // Header
                Text(
                    text = "Newton House",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = WebTealBrand
                )
                Text(
                    text = "Student Intranet",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = WebSlateIcon
                )

                Spacer(modifier = Modifier.height(24.dp))
                HorizontalDivider(color = WebDivider)
                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Sign in to your account",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = WebCharcoalText
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Use your school username and password",
                    fontSize = 12.sp,
                    color = WebSlateIcon
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Username
                OutlinedTextField(
                    value = username,
                    onValueChange = {
                        username = it
                        viewModel.resetError()
                    },
                    label = { Text("Username") },
                    singleLine = true,
                    enabled = state !is AuthUiState.Loading,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Password
                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        viewModel.resetError()
                    },
                    label = { Text("Password") },
                    singleLine = true,
                    enabled = state !is AuthUiState.Loading,
                    visualTransformation = if (passwordVisible)
                        VisualTransformation.None else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    trailingIcon = {
                        Text(
                            text = if (passwordVisible) "Hide" else "Show",
                            color = WebTealBrand,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            modifier = Modifier
                                .clickable { passwordVisible = !passwordVisible }
                                .padding(12.dp)
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                // Error message
                if (state is AuthUiState.Error) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = (state as AuthUiState.Error).message,
                        color = NewtonRed,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Login button
                Button(
                    onClick = { viewModel.login(username.trim(), password) },
                    enabled = state !is AuthUiState.Loading &&
                            username.isNotBlank() &&
                            password.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = WebTealBrand),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    if (state is AuthUiState.Loading) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text("Sign In", fontWeight = FontWeight.Bold)
                    }
                }

                if (canUseBiometricLogin && BiometricHelper.isBiometricAvailable(context)) {
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedButton(
                        onClick = { startBiometricLogin() },
                        enabled = state !is AuthUiState.Loading,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Fingerprint,
                            contentDescription = null,
                            tint = WebTealBrand
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.biometric_sign_in),
                            color = WebTealBrand,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                if (biometricError != null) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = biometricError!!,
                        color = NewtonRed,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Your credentials are sent securely to the Newton House API.",
                    fontSize = 10.sp,
                    color = WebSlateIcon
                )
            }
        }
    }
}