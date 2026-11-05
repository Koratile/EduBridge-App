package intranet.newtonhouse

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.fragment.app.FragmentActivity
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import dagger.hilt.android.AndroidEntryPoint
import intranet.newtonhouse.data.model.User
import intranet.newtonhouse.ui.screens.LoginScreen
import intranet.newtonhouse.ui.screens.MainScreen
import intranet.newtonhouse.ui.theme.NewtonHouseTheme

@AndroidEntryPoint
class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewtonHouseTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    var currentUser by remember { mutableStateOf<User?>(null) }

                    if (currentUser == null) {
                        LoginScreen(
                            onLoginSuccess = { user -> currentUser = user }
                        )
                    } else {
                        MainScreen(
                            user = currentUser!!,
                            onLogout = { currentUser = null }
                        )
                    }
                }
            }
        }
    }
}
