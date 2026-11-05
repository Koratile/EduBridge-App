package intranet.newtonhouse

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
<<<<<<< Updated upstream
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.Button
=======
>>>>>>> Stashed changes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
<<<<<<< Updated upstream
import androidx.compose.ui.unit.dp
import androidx.fragment.app.FragmentActivity
import dagger.hilt.android.AndroidEntryPoint
import intranet.newtonhouse.data.model.User
=======
import androidx.fragment.app.FragmentActivity
import dagger.hilt.android.AndroidEntryPoint
import intranet.newtonhouse.data.model.User
import intranet.newtonhouse.ui.navigation.AppNavHost
>>>>>>> Stashed changes
import intranet.newtonhouse.ui.screens.LoginScreen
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

                    val user = currentUser
                    if (user == null) {
                        LoginScreen(
                            onLoginSuccess = { loggedInUser -> currentUser = loggedInUser }
                        )
                    } else {
<<<<<<< Updated upstream
                        PostLoginScreen(
                            user = user,
=======
                        AppNavHost(
                            user = currentUser!!,
>>>>>>> Stashed changes
                            onLogout = { currentUser = null }
                        )
                    }
                }
            }
        }
    }
<<<<<<< Updated upstream
}

@Composable
private fun PostLoginScreen(user: User, onLogout: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome, ${user.name}")
        Text("Role: ${user.role.name}")
        Text("Email: ${user.email}")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onLogout) {
            Text("Log out")
        }
    }
=======
>>>>>>> Stashed changes
}