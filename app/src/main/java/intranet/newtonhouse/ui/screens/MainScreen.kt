package intranet.newtonhouse.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import intranet.newtonhouse.R
import intranet.newtonhouse.data.model.Role
import intranet.newtonhouse.data.model.User
import intranet.newtonhouse.ui.theme.*
import intranet.newtonhouse.ui.viewmodel.AcademicViewModel
import intranet.newtonhouse.ui.viewmodel.InvoicesViewModel
import intranet.newtonhouse.ui.viewmodel.MainViewModel
import kotlinx.coroutines.launch

data class SidebarItem(
    val route: String,
    val labelId: Int,
    val icon: ImageVector,
    val allowedRoles: List<Role>
)

val everyRole = listOf(
    Role.ADMIN,
    Role.TEACHER,
    Role.HEAD_OF_DEPARTMENT,
    Role.PARENT,
    Role.STUDENT,
    Role.UNKNOWN
)

val staffRoles = listOf(
    Role.ADMIN,
    Role.TEACHER,
    Role.HEAD_OF_DEPARTMENT
)

val mainSidebarItems = listOf(
    SidebarItem("/Dashboard", R.string.nav_home, Icons.Outlined.Dashboard, everyRole),
    SidebarItem("/Academic", R.string.academic_centre, Icons.Outlined.School, everyRole),
    SidebarItem("/Assessments", R.string.marks_moderation, Icons.Outlined.TaskAlt, staffRoles),
    SidebarItem("/Students", R.string.students_list, Icons.Outlined.PeopleOutline, staffRoles),
    SidebarItem("/Notices", R.string.notice_board, Icons.Outlined.Campaign, everyRole),
    SidebarItem("/Calendar", R.string.calendar_title, Icons.Outlined.CalendarMonth, everyRole),
    SidebarItem("/Maps", R.string.campus_maps, Icons.Outlined.Map, everyRole),
    SidebarItem("/Gallery", R.string.media_gallery, Icons.Outlined.PhotoLibrary, everyRole),
    SidebarItem("/Forms", R.string.forms_title, Icons.Outlined.Description, listOf(Role.ADMIN, Role.PARENT)),
    SidebarItem("/Payments", R.string.invoices_and_fees, Icons.Outlined.Payments, listOf(Role.ADMIN, Role.PARENT)),
    SidebarItem("/Wellness", R.string.wellness_title, Icons.Outlined.FavoriteBorder, staffRoles),
    SidebarItem("/Contacts", R.string.contacts_directory, Icons.Outlined.ContactPage, everyRole),
    SidebarItem("/Admin", R.string.admin_console, Icons.Outlined.AdminPanelSettings, listOf(Role.ADMIN)),
    SidebarItem("/Settings", R.string.settings_title_intranet, Icons.Outlined.Settings, everyRole)
)

fun sidebarItemsForRole(role: Role): List<SidebarItem> {
    val itemsForThisRole = mutableListOf<SidebarItem>()

    for (item in mainSidebarItems) {
        if (item.allowedRoles.contains(role)) {
            itemsForThisRole.add(item)
        }
    }

    return itemsForThisRole
}

fun findSidebarItem(route: String): SidebarItem? {
    for (item in mainSidebarItems) {
        if (item.route == route) {
            return item
        }
    }
    return null
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    user: User,
    onLogout: () -> Unit,
    mainViewModel: MainViewModel = hiltViewModel()
) {
    var currentRoute by remember { mutableStateOf("/Dashboard") }
    var ttsEnabled by remember { mutableStateOf(false) }

    val studentId by mainViewModel.studentId.collectAsState()

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val menuItems = sidebarItemsForRole(user.role)

    LaunchedEffect(user.id) {
        mainViewModel.loadStudentId(user)
    }

    BackHandler(enabled = drawerState.isOpen || currentRoute != "/Dashboard") {
        if (drawerState.isOpen) {
            scope.launch { drawerState.close() }
        } else {
            currentRoute = "/Dashboard"
        }
    }

    val currentItem = findSidebarItem(currentRoute)
    val pageTitle = if (currentItem != null) {
        stringResource(currentItem.labelId)
    } else {
        stringResource(R.string.app_name)
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .verticalScroll(rememberScrollState())
                ) {
                    DrawerHeader(user = user)

                    Spacer(modifier = Modifier.height(8.dp))

                    for (item in menuItems) {
                        NavigationDrawerItem(
                            label = { Text(stringResource(item.labelId)) },
                            icon = { Icon(item.icon, contentDescription = null) },
                            selected = currentRoute == item.route,
                            onClick = {
                                currentRoute = item.route
                                scope.launch { drawerState.close() }
                            },
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = WebActiveItemBg,
                                selectedIconColor = WebTealBrand,
                                selectedTextColor = WebTealBrand
                            ),
                            modifier = Modifier.padding(horizontal = 12.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(color = WebDivider)
                    Spacer(modifier = Modifier.height(8.dp))

                    NavigationDrawerItem(
                        label = { Text(stringResource(R.string.action_logout), color = NewtonRed) },
                        icon = { Icon(Icons.AutoMirrored.Outlined.Logout, contentDescription = null, tint = NewtonRed) },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            onLogout()
                        },
                        modifier = Modifier.padding(horizontal = 12.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(pageTitle, fontWeight = FontWeight.Bold)
                    },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Filled.Menu, contentDescription = stringResource(R.string.nav_open_menu))
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = WebHeaderCyan,
                        titleContentColor = WebCharcoalText,
                        navigationIconContentColor = WebTealBrand
                    )
                )
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                PageContent(
                    route = currentRoute,
                    user = user,
                    studentId = studentId,
                    ttsEnabled = ttsEnabled,
                    onToggleTts = { ttsEnabled = !ttsEnabled },
                    onNavigate = { newRoute -> currentRoute = newRoute },
                    onLogout = onLogout
                )
            }
        }
    }
}

@Composable
fun PageContent(
    route: String,
    user: User,
    studentId: Int,
    ttsEnabled: Boolean,
    onToggleTts: () -> Unit,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit
) {
    when (route) {
        "/Dashboard" -> {
            DashboardScreen(user = user, onNavigate = onNavigate)
        }
        "/Academic" -> {
            val academicViewModel: AcademicViewModel = hiltViewModel()
            AcademicScreen(user = user, studentId = studentId, academicViewModel = academicViewModel)
        }
        "/Assessments" -> {
            AssessmentsScreen(user = user, studentId = studentId)
        }
        "/Students" -> {
            StudentsScreen()
        }
        "/Maps" -> {
            MapsScreen()
        }
        "/Gallery" -> {
            GalleryScreen()
        }
        "/Forms" -> {
            FormsScreen(studentId = studentId)
        }
        "/Payments" -> {
            val invoicesViewModel: InvoicesViewModel = hiltViewModel()
            InvoicesScreen(studentId = studentId, invoicesViewModel = invoicesViewModel)
        }
        "/Wellness" -> {
            WellnessScreen(user = user)
        }
        "/Contacts" -> {
            ContactsScreen()
        }
        "/Admin" -> {
            AdminScreen()
        }
        "/Settings" -> {
            SettingsScreen(
                user = user,
                ttsEnabled = ttsEnabled,
                onToggleTts = onToggleTts,
                onLogout = onLogout
            )
        }
        else -> {
            ComingSoonScreen(route = route)
        }
    }
}

@Composable
fun DrawerHeader(user: User) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(WebHeaderCyan)
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = CircleShape,
            color = WebTealBrand,
            modifier = Modifier.size(48.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = user.name.take(1).uppercase(),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column {
            Text(
                text = "Newton House",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp,
                color = WebCharcoalText
            )
            Text(
                text = stringResource(R.string.nav_signed_in_as, user.name),
                fontSize = 12.sp,
                color = WebSlateIcon
            )
            Text(
                text = user.role.name,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = WebTealBrand
            )
        }
    }
}

@Composable
fun ComingSoonScreen(route: String) {
    val item = findSidebarItem(route)
    val title = if (item != null) {
        stringResource(item.labelId)
    } else {
        route.removePrefix("/")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Outlined.Construction,
            contentDescription = null,
            tint = WebTealBrand,
            modifier = Modifier.size(48.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = WebCharcoalText)
        Spacer(modifier = Modifier.height(4.dp))
        Text(stringResource(R.string.nav_coming_soon), fontSize = 13.sp, color = WebSlateIcon)
    }
}
