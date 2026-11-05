package intranet.newtonhouse.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.TrendingUp
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import intranet.newtonhouse.data.remote.dto.*
import intranet.newtonhouse.data.model.User
import intranet.newtonhouse.network.AzureApiClient
import intranet.newtonhouse.ui.screens.mainSidebarItems
import intranet.newtonhouse.ui.theme.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import intranet.newtonhouse.ui.viewmodel.DashboardViewModel

@Composable
fun DashboardScreen(
    user: User,
    onNavigate: (String) -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(user.id) {
        viewModel.loadDashboard(user.id)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, WebDivider),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp).fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "Welcome back, ${user.name}",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                "Role: ${user.role.name}",
                                fontSize = 12.sp,
                                color = WebTealBrand,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }

        if (state.isLoading) {
            item {
                LinearProgressIndicator(color = WebTealBrand, modifier = Modifier.fillMaxWidth())
            }
        }

        if (state.error != null) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = NewtonRed.copy(alpha = 0.1f))) {
                    Text(
                        text = state.error!!,
                        color = NewtonRed,
                        modifier = Modifier.padding(12.dp),
                        fontSize = 13.sp
                    )
                }
            }
        }

        // --- 2. KPI METRICS ---
        item {
            val s = state.stats
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    MetricKpiCard(
                        title = "Attendance Rate",
                        value = "${s?.attendanceRate ?: 0.0}%",
                        subtitle = "Target: 90.0%",
                        badgeText = "Excellent",
                        badgeColor = NewtonGreen,
                        icon = Icons.Outlined.CheckCircle,
                        modifier = Modifier.weight(1f)
                    )
                    MetricKpiCard(
                        title = "Academic Average",
                        value = "${s?.overallAverage ?: 0.0}%",
                        subtitle = "This Term",
                        badgeText = "+3.2%",
                        badgeColor = WebTealBrand,
                        icon = Icons.AutoMirrored.Outlined.TrendingUp,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    MetricKpiCard(
                        title = "Total Students",
                        value = "${s?.students ?: 0}",
                        subtitle = "Enrolled Pupil Roster",
                        badgeText = "Active",
                        badgeColor = WebTealBrand,
                        icon = Icons.Outlined.PeopleOutline,
                        modifier = Modifier.weight(1f)
                    )
                    MetricKpiCard(
                        title = "Pending Consents",
                        value = "${s?.pendingConsents ?: 0} Forms",
                        subtitle = "Action Required",
                        badgeText = "Pending",
                        badgeColor = NewtonAmber,
                        icon = Icons.Outlined.AssignmentLate,
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigate("/Forms") }
                    )
                }
            }
        }

        // --- 3. WEEKLY ATTENDANCE BAR CHART (kept UI, fed by state.weeklyAttendance) ---
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, WebDivider),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp).fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Weekly Attendance Trend", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = WebCharcoalText)
                            Text("Mon – Fri Attendance Percentages", fontSize = 12.sp, color = WebSlateIcon)
                        }
                        Surface(color = WebActiveItemBg, shape = RoundedCornerShape(8.dp)) {
                            Text("Avg ${state.weeklyAttendance.map { it.second }.average().toInt()}%", color = WebTealBrand, fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    val dayData = state.weeklyAttendance.ifEmpty {
                        listOf("Mon" to 0f, "Tue" to 0f, "Wed" to 0f, "Thu" to 0f, "Fri" to 0f)
                    }
                    val barColor = WebTealBrand

                    Box(modifier = Modifier.fillMaxWidth().height(160.dp)) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val canvasWidth = size.width
                            val canvasHeight = size.height
                            val bottomLabelSpace = 30.dp.toPx()
                            val topPadding = 20.dp.toPx()
                            val chartHeight = canvasHeight - bottomLabelSpace - topPadding

                            val targetY = topPadding + chartHeight * (1f - 0.90f)
                            drawLine(color = Color.LightGray, start = Offset(0f, targetY), end = Offset(canvasWidth, targetY), strokeWidth = 2f)

                            val barWidth = 28.dp.toPx()
                            val numBars = dayData.size
                            val spacing = (canvasWidth - (barWidth * numBars)) / (numBars + 1)

                            dayData.forEachIndexed { index, pair ->
                                val x = spacing + index * (barWidth + spacing)
                                val barHeight = chartHeight * (pair.second / 100f)
                                val y = topPadding + (chartHeight - barHeight)
                                drawRoundRect(
                                    color = barColor,
                                    topLeft = Offset(x, y),
                                    size = Size(barWidth, barHeight.coerceAtLeast(0f)),
                                    cornerRadius = CornerRadius(8f, 8f)
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            dayData.forEach { pair ->
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("${pair.second.toInt()}%", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = WebTealBrand)
                                    Text(pair.first, fontSize = 11.sp, color = WebSlateIcon)
                                }
                            }
                        }
                    }
                }
            }
        }

        // --- 4. TERM PROGRESSION LINE CHART ---
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, WebDivider),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp).fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Term Mark Progression", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = WebCharcoalText)
                            Text("Overall Average per Term", fontSize = 12.sp, color = WebSlateIcon)
                        }
                        Text("Current: ${state.currentTermAverage}%", fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = WebTealBrand)
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    val termPoints = state.termProgression.ifEmpty {
                        listOf("Term 1" to 0f, "Term 2" to 0f, "Term 3" to 0f, "Term 4" to 0f)
                    }

                    Box(modifier = Modifier.fillMaxWidth().height(150.dp)) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val w = size.width
                            val h = size.height - 30.dp.toPx()
                            val padX = 30.dp.toPx()
                            val usableWidth = w - (padX * 2)

                            val minVal = 0f
                            val maxVal = 100f

                            val points = termPoints.mapIndexed { i, pair ->
                                val x = if (termPoints.size > 1) padX + i * (usableWidth / (termPoints.size - 1)) else padX
                                val y = h - ((pair.second - minVal) / (maxVal - minVal)) * h
                                Offset(x, y)
                            }

                            if (points.size >= 2) {
                                val fillPath = Path().apply {
                                    moveTo(points.first().x, h)
                                    points.forEach { lineTo(it.x, it.y) }
                                    lineTo(points.last().x, h)
                                    close()
                                }
                                drawPath(path = fillPath, brush = Brush.verticalGradient(
                                    colors = listOf(WebTealBrand.copy(alpha = 0.25f), Color.Transparent)
                                ))

                                val strokePath = Path().apply {
                                    moveTo(points.first().x, points.first().y)
                                    points.forEach { lineTo(it.x, it.y) }
                                }
                                drawPath(path = strokePath, color = WebTealBrand, style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round))
                            }

                            points.forEach { pt ->
                                drawCircle(color = Color.White, radius = 6.dp.toPx(), center = pt)
                                drawCircle(color = WebTealBrand, radius = 4.dp.toPx(), center = pt)
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            termPoints.forEach { pair ->
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("${pair.second.toInt()}%", fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = WebTealBrand)
                                    Text(pair.first, fontSize = 11.sp, color = WebSlateIcon)
                                }
                            }
                        }
                    }
                }
            }
        }

        // --- 5. SUBJECT MARKS BREAKDOWN ---
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, WebDivider),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp).fillMaxWidth()) {
                    Text("Subject Performance Overview", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = WebCharcoalText)
                    Spacer(modifier = Modifier.height(14.dp))

                    if (state.subjectBreakdown.isEmpty()) {
                        Text("No subject data yet", fontSize = 13.sp, color = WebSlateIcon, modifier = Modifier.padding(vertical = 8.dp))
                    } else {
                        val colors = listOf(WebTealBrand, Color(0xFF2563EB), NewtonGreen, NewtonAmber)
                        state.subjectBreakdown.forEachIndexed { index, (subject, mark) ->
                            val col = colors[index % colors.size]
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(col))
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(subject, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = WebCharcoalText)
                                }
                                Surface(color = col.copy(alpha = 0.12f), shape = RoundedCornerShape(6.dp)) {
                                    Text("${mark.toInt()}%", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = col, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp))
                                }
                            }
                            HorizontalDivider(color = WebDivider.copy(alpha = 0.5f))
                        }
                    }
                }
            }
        }

        // --- 6. UPCOMING ASSESSMENTS ---
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, WebDivider),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp).fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Upcoming Assessments", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = WebCharcoalText)
                        TextButton(onClick = { onNavigate("/Calendar") }) {
                            Text("View All", color = WebTealBrand, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))

                    if (state.upcomingAssessments.isEmpty()) {
                        Text("No upcoming assessments", fontSize = 13.sp, color = WebSlateIcon, modifier = Modifier.padding(vertical = 8.dp))
                    } else {
                        state.upcomingAssessments.forEach { (title, date, marks) ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = WebPageBg),
                                border = BorderStroke(1.dp, WebDivider),
                                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp).fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Outlined.Event, contentDescription = null, tint = WebTealBrand, modifier = Modifier.size(20.dp))
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column {
                                            Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = WebCharcoalText)
                                            Text("Due: $date", fontSize = 11.sp, color = WebSlateIcon)
                                        }
                                    }
                                    Surface(color = WebActiveItemBg, shape = RoundedCornerShape(6.dp)) {
                                        Text(marks, color = WebTealBrand, fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // --- 7. QUICK NAVIGATION TILES (static list per role) ---
        val quickLinks = viewModel.quickLinksForRole(user.role.name)
        if (quickLinks.isNotEmpty()) {
            item {
                Text("Quick Navigation", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = WebCharcoalText)
            }
            items(quickLinks) { link ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, WebDivider),
                    modifier = Modifier.fillMaxWidth().clickable { onNavigate(link.route) }
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(40.dp).clip(RoundedCornerShape(8.dp)).background(WebActiveItemBg),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(link.icon, contentDescription = null, tint = WebTealBrand)
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Text(link.label, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = WebCharcoalText)
                    }
                }
            }
        }
    }
}

@Composable
fun MetricKpiCard(
    title: String,
    value: String,
    subtitle: String,
    badgeText: String,
    badgeColor: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, WebDivider),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier.then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(32.dp).clip(RoundedCornerShape(8.dp)).background(badgeColor.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = badgeColor, modifier = Modifier.size(18.dp))
                }
                Surface(color = badgeColor.copy(alpha = 0.12f), shape = RoundedCornerShape(10.dp)) {
                    Text(badgeText, color = badgeColor, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(value, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = WebCharcoalText)
            Text(title, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = WebTealBrand)
            Spacer(modifier = Modifier.height(2.dp))
            Text(subtitle, fontSize = 10.sp, color = WebSlateIcon)
        }
    }
}
