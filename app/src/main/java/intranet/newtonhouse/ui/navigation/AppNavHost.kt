package intranet.newtonhouse.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import intranet.newtonhouse.data.model.Role
import intranet.newtonhouse.data.model.User
import intranet.newtonhouse.ui.screens.*
import intranet.newtonhouse.ui.viewmodel.DashboardViewModel

private data class NavItem(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val allowedRoles: Set<Role>
)

private val navItems = listOf(
    NavItem("dashboard", "Dashboard", Icons.Outlined.Home,
        setOf(Role.ADMIN, Role.TEACHER, Role.HEAD_OF_DEPARTMENT, Role.PARENT, Role.STUDENT)),
    NavItem("academic", "Academic", Icons.Outlined.School,
        setOf(Role.ADMIN, Role.TEACHER, Role.HEAD_OF_DEPARTMENT, Role.PARENT, Role.STUDENT)),
    NavItem("notices", "Notices", Icons.Outlined.Notifications,
        setOf(Role.ADMIN, Role.TEACHER, Role.HEAD_OF_DEPARTMENT, Role.PARENT, Role.STUDENT)),
    NavItem("contacts", "Contacts", Icons.Outlined.ContactPage,
        setOf(Role.ADMIN, Role.TEACHER, Role.HEAD_OF_DEPARTMENT, Role.PARENT, Role.STUDENT)),
    NavItem("payments", "Payments", Icons.Outlined.CreditCard,
        setOf(Role.ADMIN, Role.PARENT)),
    NavItem("settings", "Settings", Icons.Outlined.Settings,
        setOf(Role.ADMIN, Role.TEACHER, Role.HEAD_OF_DEPARTMENT, Role.PARENT, Role.STUDENT))
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavHost(
    user: User,
    onLogout: () -> Unit,
    dashboardViewModel: DashboardViewModel = hiltViewModel()
) {
    val navController = rememberNavController()
    val dashboardState by dashboardViewModel.state.collectAsState()
    val selectedChild = dashboardState.children.firstOrNull { it.id == dashboardState.selectedChildId }

    val visibleItems = navItems.filter { user.role in it.allowedRoles }
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route ?: "dashboard"
    val currentTitle = navItems.find { it.route == currentRoute }?.label ?: "Dashboard"

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(currentTitle) })
        },
        bottomBar = {
            NavigationBar {
                visibleItems.forEach { item ->
                    NavigationBarItem(
                        selected = currentRoute == item.route,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo("dashboard") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "dashboard",
            modifier = Modifier.padding(padding)
        ) {
            composable("dashboard") {
                RoleBasedDashboardScreen(
                    user = user,
                    state = dashboardState,
                    selectedChild = selectedChild,
                    onSelectChild = { dashboardViewModel.selectChild(it.id) },
                    onNavigate = { route -> navController.navigate(route) }
                )
            }

            composable("academic") {
                AcademicScreen(
                    user = user,
                    studentId = selectedChild?.id ?: 0
                )
            }

            composable("notices") {
                NoticesScreen(
                    user = user,
                    noticesViewModel = hiltViewModel()          // ← FIXED
                )
            }

            composable("contacts") {
                ContactsScreen()
            }

            composable("payments") {
                PaymentsScreen(studentId = selectedChild?.id ?: 0)
            }

            composable("settings") {
                SettingsScreen(
                    user = user,
                    ttsEnabled = false,
                    onToggleTts = {},
                    onLogout = onLogout
                )
            }
        }
    }
}

@Composable
fun PaymentsScreen(studentId: Int) {
    TODO("Not yet implemented")
}

