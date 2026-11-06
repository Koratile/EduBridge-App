package intranet.newtonhouse

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.fragment.app.FragmentActivity
import androidx.hilt.navigation.compose.hiltViewModel
import dagger.hilt.android.AndroidEntryPoint
import intranet.newtonhouse.data.remote.model.User
import intranet.newtonhouse.ui.components.LanguageProvider
import intranet.newtonhouse.ui.navigation.AppNavHost
import intranet.newtonhouse.ui.screens.LoginScreen
import intranet.newtonhouse.ui.theme.NewtonHouseTheme
import intranet.newtonhouse.ui.viewmodel.AppPreferencesViewModel
import intranet.newtonhouse.ui.viewmodel.AuthViewModel

@AndroidEntryPoint
class MainActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val appPreferencesViewModel: AppPreferencesViewModel = hiltViewModel()
            val languageCode by appPreferencesViewModel.languageCode.collectAsState()
            val authViewModel: AuthViewModel = hiltViewModel()

            LanguageProvider(languageCode = languageCode) {
                NewtonHouseTheme {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        var currentUser by remember { mutableStateOf<User?>(null) }

                        val user = currentUser
                        if (user == null) {
                            LoginScreen(
                                onLoginSuccess = { loggedInUser -> currentUser = loggedInUser }
                            )
                        } else {
                            AppNavHost(
                                user = currentUser!!,
                                onLogout = { authViewModel.logout { currentUser = null } }
                            )
                        }
                    }
                }
            }
        }
    }
}
