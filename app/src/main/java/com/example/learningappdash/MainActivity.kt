package com.example.learningappdash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learningappdash.ui.theme.LearningAppDashTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningAppDashTheme {
                Scaffold(
                    topBar = { DashboardTopBar() },
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color(0xFFF5F5F5)
                ) { innerPadding ->
                    DashboardContent(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardTopBar() {
    TopAppBar(
        title = {
            Text("Smart Learning", color = Color.White)
        },
        navigationIcon = {
            IconButton(onClick = { }) {
                Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
            }
        },
        actions = {
            IconButton(onClick = { }) {
                Icon(Icons.Default.MoreVert, contentDescription = "More", tint = Color.White)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFF1976D2)
        )
    )
}

@Composable
fun DashboardContent(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item { CategorySelector() }

        item { SectionHeader("Popular Courses:") }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                CourseItem("Kotlin Programming", 0.8f, "80%", Color(0xFF1976D2), Icons.Default.PlayArrow)
                CourseItem("UI/UX Design", 0.5f, "50%", Color(0xFFF57C00), Icons.Default.Settings)
            }
        }

        item { SectionHeader("Featured Technologies:") }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                items(listOf("Java", "Android", "AI", "Web Dev")) { tech ->
                    TechIconItem(tech)
                }
            }
        }

        item { SectionHeader("Recommended Topics:") }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(listOf("Machine Learning", "Data Science", "Cyber Security")) { topic ->
                    TopicCard(topic)
                }
            }
        }

        item { RatingAndProgressSummary() }
    }
}

@Composable
fun CategorySelector() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Select Category", color = Color.Gray)
            Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = Color.DarkGray)
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(text = title, fontSize = 16.sp, fontWeight = FontWeight.Bold)
}

@Composable
fun CourseItem(title: String, progress: Float, progressText: String, iconColor: Color, icon: ImageVector) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(iconColor, RoundedCornerShape(4.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp))
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.height(8.dp).weight(1f).background(Color.LightGray, RoundedCornerShape(4.dp)),
                        color = if (progress > 0.7f) Color(0xFF4CAF50) else Color(0xFF2196F3),
                        strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(progressText, fontSize = 11.sp, color = Color.Gray)
                }
            }

            Row(modifier = Modifier.padding(start = 8.dp)) {
                repeat(4) { Icon(Icons.Default.Star, null, tint = Color(0xFFFFB300), modifier = Modifier.size(14.dp)) }
                Icon(Icons.Default.Star, null, tint = Color.LightGray, modifier = Modifier.size(14.dp))
            }
        }
    }
}

@Composable
fun TechIconItem(name: String) {
    val (icon, color) = when(name) {
        "Java" -> Icons.Default.Warning to Color(0xFFF57C00)
        "Android" -> Icons.Default.CheckCircle to Color(0xFF4CAF50)
        "AI" -> Icons.Default.Info to Color(0xFF0288D1)
        else -> Icons.Default.AccountBox to Color(0xFF673AB7)
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Card(
            modifier = Modifier.size(55.dp),
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                Icon(icon, contentDescription = name, tint = color, modifier = Modifier.size(28.dp))
            }
        }
        Text(name, fontSize = 11.sp, modifier = Modifier.padding(top = 4.dp))
    }
}

@Composable
fun TopicCard(title: String) {
    Card(
        modifier = Modifier.size(width = 130.dp, height = 70.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize().background(Color(0xFF0D47A1))) {
            Text(
                text = title,
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(8.dp).align(Alignment.TopStart)
            )
        }
    }
}

@Composable
fun RatingAndProgressSummary() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row {
            repeat(5) {
                Icon(Icons.Default.Star, null, tint = Color(0xFFFFB300), modifier = Modifier.size(28.dp))
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            LinearProgressIndicator(
                progress = { 0.65f },
                modifier = Modifier.height(14.dp).weight(1f),
                color = Color(0xFF4CAF50),
                trackColor = Color(0xFFE0E0E0),
                strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
            )
            Text("65%", modifier = Modifier.padding(start = 12.dp), fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}
