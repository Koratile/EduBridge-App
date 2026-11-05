package intranet.newtonhouse

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.fragment.app.FragmentActivity
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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
                        // Temporary post-login screen
                        // PostLoginScreen(
                        //     user = currentUser!!,
                        //     onLogout = { currentUser = null }
                        // )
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

// @Composable
// private fun PostLoginScreen(user: User, onLogout: () -> Unit) {
//     androidx.compose.foundation.layout.Column(
//         modifier = Modifier.fillMaxSize(),
//         verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
//         horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
//     ) {
//         androidx.compose.material3.Text("Welcome, ${user.name}")
//         androidx.compose.material3.Text("Role: ${user.role.name}")
//         androidx.compose.material3.Text("Email: ${user.email}")
//         androidx.compose.foundation.layout.Spacer(
//             modifier = Modifier.height(16.dp)
//         )
//         androidx.compose.material3.Button(onClick = onLogout) {
//             androidx.compose.material3.Text("Log out")
//         }
//     }
// }
