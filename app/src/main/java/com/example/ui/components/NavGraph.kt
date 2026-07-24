package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.EmergencyScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.MoodTrackerScreen
import com.example.ui.screens.VideosScreen
import com.example.ui.screens.WellnessScreen
import com.example.ui.theme.NaturalMintAccent
import com.example.ui.theme.NaturalMintContainer
import com.example.ui.theme.NaturalSagePrimary
import com.example.ui.theme.OnNaturalMintContainer
import com.example.ui.viewmodel.MindCareViewModel

sealed class Screen(val route: String, val title: String, val subtitle: String, val icon: ImageVector) {
    object Home : Screen("home", "Dashboard", "Overview & Facial AI", Icons.Default.Home)
    object Chat : Screen("chat", "AI Chat Companion", "Knowledge-Grounded Therapy", Icons.Default.ChatBubbleOutline)
    object Mood : Screen("mood", "Mood Analytics", "Trends & Logging", Icons.Default.Analytics)
    object Library : Screen("library", "Knowledge Library", "CBT & Grounding Guides", Icons.Default.MenuBook)
    object Videos : Screen("videos", "Video Studio", "Expert Mental Health Content", Icons.Default.VideoLibrary)
    object Wellness : Screen("wellness", "Wellness Toolkit", "Breathing & Exercises", Icons.Default.SelfImprovement)
    object Emergency : Screen("emergency", "Crisis Helpline", "24/7 Live Support", Icons.Default.HealthAndSafety)
}

@Composable
fun MainAppNavigation(viewModel: MindCareViewModel) {
    val navController = rememberNavController()
    val navItems = listOf(
        Screen.Home,
        Screen.Chat,
        Screen.Mood,
        Screen.Library,
        Screen.Videos,
        Screen.Wellness,
        Screen.Emergency
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Screen.Home.route
    val currentScreen = navItems.find { it.route == currentRoute } ?: Screen.Home
    val facialMoodState by viewModel.facialMoodState.collectAsState()

    // Full Screen Desktop Application Window Frame
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Desktop Top Title Bar (Window controls + App Title + Fullscreen Indicator)
        DesktopWindowTitleBar()

        // Main Desktop Body (Sidebar Nav + Workspace Workspace)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            // Left Web/Desktop Sidebar Navigation
            WebSidebarNav(
                navItems = navItems,
                currentRoute = currentRoute,
                onNavigate = { screen ->
                    if (currentRoute != screen.route) {
                        navController.navigate(screen.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                modifier = Modifier
                    .width(260.dp)
                    .fillMaxHeight()
            )

            // Main Desktop Workspace Workspace
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                // Desktop Header Dashboard Bar
                WebTopHeader(
                    currentScreen = currentScreen,
                    detectedMood = facialMoodState.moodName,
                    onEmergencyClick = { navController.navigate(Screen.Emergency.route) }
                )

                // Desktop Content Workspace Area
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Home.route,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        composable(Screen.Home.route) {
                            HomeScreen(
                                viewModel = viewModel,
                                onNavigateToChat = { navController.navigate(Screen.Chat.route) },
                                onNavigateToMood = { navController.navigate(Screen.Mood.route) },
                                onNavigateToLibrary = { navController.navigate(Screen.Library.route) },
                                onNavigateToEmergency = { navController.navigate(Screen.Emergency.route) }
                            )
                        }

                        composable(Screen.Chat.route) {
                            ChatScreen(viewModel = viewModel)
                        }

                        composable(Screen.Mood.route) {
                            MoodTrackerScreen(viewModel = viewModel)
                        }

                        composable(Screen.Library.route) {
                            LibraryScreen(viewModel = viewModel)
                        }

                        composable(Screen.Videos.route) {
                            VideosScreen(viewModel = viewModel)
                        }

                        composable(Screen.Wellness.route) {
                            WellnessScreen(viewModel = viewModel)
                        }

                        composable(Screen.Emergency.route) {
                            EmergencyScreen()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DesktopWindowTitleBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(36.dp)
            .background(Color(0xFF1E2421))
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // macOS/Desktop Window Controls (Close, Minimize, Expand)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFF5F56)) // Red Close
            )
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFFBD2E)) // Yellow Minimize
            )
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF27C93F)) // Green Fullscreen
            )
        }

        // Center Title & URL Badge
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .background(Color(0xFF2C3530))
                .padding(horizontal = 16.dp, vertical = 3.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = null,
                tint = NaturalMintAccent,
                modifier = Modifier.size(12.dp)
            )
            Text(
                text = "MindCare AI Studio • Desktop App (Full Screen)",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFE2E8F0)
            )
        }

        // Desktop App Status Badge
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF4ADE80))
            )
            Text(
                text = "ONLINE • 60 FPS",
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF94A3B8)
            )
        }
    }
}

@Composable
fun WebSidebarNav(
    navItems: List<Screen>,
    currentRoute: String,
    onNavigate: (Screen) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.padding(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Web Brand Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 20.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(NaturalMintAccent),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Psychology,
                        contentDescription = "MindCare Logo",
                        tint = OnNaturalMintContainer,
                        modifier = Modifier.size(26.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "MindCare AI",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF22C55E))
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Web Dashboard • Active",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            color = NaturalSagePrimary
                        )
                    }
                }
            }

            // User Badge Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                colors = CardDefaults.cardColors(containerColor = NaturalMintContainer),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(NaturalSagePrimary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "SM",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Sarah Miller",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = OnNaturalMintContainer
                        )
                        Text(
                            text = "MindCare Pro Web",
                            fontSize = 10.sp,
                            color = NaturalSagePrimary
                        )
                    }
                }
            }

            Text(
                text = "MAIN MENU",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
            )

            // Web Navigation Links
            navItems.forEach { screen ->
                val isSelected = currentRoute == screen.route
                val bgColor = if (isSelected) NaturalMintContainer else Color.Transparent
                val contentColor = if (isSelected) NaturalSagePrimary else MaterialTheme.colorScheme.onSurfaceVariant

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(bgColor)
                        .clickable { onNavigate(screen) }
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = screen.icon,
                        contentDescription = screen.title,
                        tint = contentColor,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = screen.title,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = contentColor
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.height(20.dp))

            // Knowledge Engine Badge
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, NaturalMintAccent.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = NaturalSagePrimary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Knowledge Engine",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = NaturalSagePrimary
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Grounded in CBT, Somatics & Evidence-based psychology.",
                        fontSize = 10.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 13.sp
                    )
                }
            }
        }
    }
}

@Composable
fun WebTopHeader(
    currentScreen: Screen,
    detectedMood: String?,
    onEmergencyClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 0.dp, end = 12.dp, top = 12.dp, bottom = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = currentScreen.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = currentScreen.subtitle,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // E2E Encryption Badge
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xFF151716))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF4ADE80))
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Encrypted",
                        tint = Color.White,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "E2E Encrypted Web AI",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White
                    )
                }

                // Mood Indicator Pill
                if (!detectedMood.isNullOrEmpty()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(NaturalMintContainer)
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "😌 Detected: $detectedMood",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = OnNaturalMintContainer
                        )
                    }
                }

                // Crisis Emergency Button
                Button(
                    onClick = onEmergencyClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFEE2E2),
                        contentColor = Color(0xFF991B1B)
                    ),
                    shape = RoundedCornerShape(50),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.HealthAndSafety,
                        contentDescription = "Crisis",
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "988 Helpline", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
