package com.seminario2026.eventpulse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.seminario2026.eventpulse.navigation.Screen
import com.seminario2026.eventpulse.ui.AuthViewModel
import com.seminario2026.eventpulse.ui.MainViewModel
import com.seminario2026.eventpulse.ui.components.NavCalendarIcon
import com.seminario2026.eventpulse.ui.components.NavFavoritesIcon
import com.seminario2026.eventpulse.ui.components.NavHomeIcon
import com.seminario2026.eventpulse.ui.components.NavMapIcon
import com.seminario2026.eventpulse.ui.components.NavPassesIcon
import com.seminario2026.eventpulse.ui.screens.EventDetailScreen
import com.seminario2026.eventpulse.ui.screens.FavoritesScreen
import com.seminario2026.eventpulse.ui.screens.ForgotPasswordScreen
import com.seminario2026.eventpulse.ui.screens.HomeScreen
import com.seminario2026.eventpulse.ui.screens.LoginScreen
import com.seminario2026.eventpulse.ui.screens.ProfileScreen
import com.seminario2026.eventpulse.ui.screens.RegisterScreen
import com.seminario2026.eventpulse.ui.screens.SavedTicketsScreen
import com.seminario2026.eventpulse.ui.screens.ScheduleScreen
import com.seminario2026.eventpulse.ui.screens.SplashScreen
import com.seminario2026.eventpulse.ui.screens.VenueMapScreen
import com.seminario2026.eventpulse.ui.theme.CyberCyan
import com.seminario2026.eventpulse.ui.theme.DarkCharcoal
import com.seminario2026.eventpulse.ui.theme.EventPulseTheme
import com.seminario2026.eventpulse.ui.theme.MidnightVoid
import com.seminario2026.eventpulse.ui.theme.MutedSilver
import com.seminario2026.eventpulse.ui.theme.NeonMagenta
import com.seminario2026.eventpulse.ui.theme.glassmorphic

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EventPulseTheme {
                EventPulseApp()
            }
        }
    }
}

@Composable
fun EventPulseApp() {
    val navController = rememberNavController()
    val context = androidx.compose.ui.platform.LocalContext.current
    val authViewModel: AuthViewModel = viewModel()
    val viewModel: MainViewModel = viewModel(
        factory = object : androidx.lifecycle.ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return MainViewModel(com.seminario2026.eventpulse.data.EventRepositoryImpl(context.applicationContext)) as T
            }
        }
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val isAuthOrDetailScreen = (currentRoute == Screen.Splash.route) ||
            (currentRoute == Screen.Login.route) ||
            (currentRoute == Screen.Register.route) ||
            (currentRoute == Screen.ForgotPassword.route) ||
            (currentRoute?.startsWith("detail") == true)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MidnightVoid
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Navigation Host using Jetpack Navigation Compose
            NavHost(
                navController = navController,
                startDestination = Screen.Home.route,
                modifier = Modifier.fillMaxSize()
            ) {
                // Splash Route
                composable(Screen.Splash.route) {
                    SplashScreen(
                        onStartClick = {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Splash.route) { inclusive = true }
                            }
                        }
                    )
                }

                // Auth Routes
                composable(Screen.Login.route) {
                    LoginScreen(
                        authViewModel = authViewModel,
                        onLoginSuccess = {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Login.route) { inclusive = true }
                            }
                        },
                        onNavigateToRegister = {
                            navController.navigate(Screen.Register.route)
                        },
                        onNavigateToForgotPassword = {
                            navController.navigate(Screen.ForgotPassword.route)
                        }
                    )
                }

                composable(Screen.Register.route) {
                    RegisterScreen(
                        authViewModel = authViewModel,
                        onRegisterSuccess = {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Register.route) { inclusive = true }
                            }
                        },
                        onNavigateToLogin = {
                            navController.popBackStack()
                        }
                    )
                }

                composable(Screen.ForgotPassword.route) {
                    ForgotPasswordScreen(
                        authViewModel = authViewModel,
                        onNavigateToLogin = {
                            navController.popBackStack()
                        }
                    )
                }

                // Main Routes
                composable(Screen.Home.route) {
                    HomeScreen(
                        viewModel = viewModel,
                        onEventClick = { eventId ->
                            navController.navigate(Screen.EventDetail.createRoute(eventId))
                        },
                        onNavigateToProfile = {
                            val isLoggedIn = authViewModel.isLoggedIn.value
                            if (isLoggedIn) {
                                navController.navigate(Screen.Profile.route)
                            } else {
                                navController.navigate(Screen.Login.route)
                            }
                        }
                    )
                }

                composable(Screen.Profile.route) {
                    ProfileScreen(
                        onNavigateToFavorites = { navController.navigate(Screen.Favorites.route) },
                        onNavigateToSavedTickets = { navController.navigate(Screen.SavedTickets.route) },
                        onLogout = {
                            authViewModel.logout()
                            navController.navigate(Screen.Login.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    )
                }

                composable(Screen.Schedule.route) {
                    ScheduleScreen(
                        viewModel = viewModel,
                        onEventClick = { eventId ->
                            navController.navigate(Screen.EventDetail.createRoute(eventId))
                        }
                    )
                }

                composable(Screen.VenueMap.route) {
                    VenueMapScreen(viewModel = viewModel)
                }

                composable(Screen.Favorites.route) {
                    FavoritesScreen(
                        viewModel = viewModel,
                        onEventClick = { eventId ->
                            navController.navigate(Screen.EventDetail.createRoute(eventId))
                        }
                    )
                }

                composable(Screen.SavedTickets.route) {
                    SavedTicketsScreen(
                        viewModel = viewModel,
                        onEventClick = { eventId ->
                            navController.navigate(Screen.EventDetail.createRoute(eventId))
                        }
                    )
                }

                composable(
                    route = Screen.EventDetail.route,
                    arguments = listOf(navArgument("eventId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val eventId = backStackEntry.arguments?.getString("eventId") ?: ""
                    EventDetailScreen(
                        eventId = eventId,
                        viewModel = viewModel,
                        authViewModel = authViewModel,
                        onBackClick = { navController.popBackStack() },
                        onNavigateToMap = { navController.navigate(Screen.VenueMap.route) },
                        onNavigateToLogin = { navController.navigate(Screen.Login.route) },
                        onNavigateToSavedTickets = { navController.navigate(Screen.SavedTickets.route) }
                    )
                }
            }

            // Bottom Navigation Bar
            if (!isAuthOrDetailScreen) {
                CyberBottomNavigation(
                    currentRoute = currentRoute,
                    onNavigateToRoute = { targetRoute ->
                        navController.navigate(targetRoute) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 16.dp, start = 12.dp, end = 12.dp)
                )
            }
        }
    }
}

@Composable
fun CyberBottomNavigation(
    currentRoute: String?,
    onNavigateToRoute: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(28.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp)
            .clip(shape)
            .glassmorphic(shape = shape, backgroundColor = DarkCharcoal.copy(alpha = 0.95f))
            .border(
                width = 1.dp,
                brush = Brush.horizontalGradient(
                    listOf(NeonMagenta.copy(alpha = 0.5f), CyberCyan.copy(alpha = 0.5f))
                ),
                shape = shape
            )
            .padding(horizontal = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Screen.bottomNavItems.forEach { item ->
                NavItem(
                    screen = item,
                    isSelected = currentRoute == item.route,
                    onClick = { onNavigateToRoute(item.route) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun NavItem(
    screen: Screen,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeColor = if (isSelected) NeonMagenta else MutedSilver

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(vertical = 4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            when (screen) {
                Screen.Home -> NavHomeIcon(color = activeColor)
                Screen.Schedule -> NavCalendarIcon(color = activeColor)
                Screen.VenueMap -> NavMapIcon(color = activeColor)
                Screen.Favorites -> NavFavoritesIcon(isSelected = isSelected, color = activeColor)
                Screen.SavedTickets -> NavPassesIcon(color = activeColor)
                else -> NavHomeIcon(color = activeColor)
            }

            if (isSelected) {
                Spacer(modifier = Modifier.padding(start = 3.dp))
                Box(
                    modifier = Modifier
                        .size(4.dp)
                        .clip(CircleShape)
                        .background(NeonMagenta)
                )
            }
        }

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = screen.label,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
            color = activeColor,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center
        )
    }
}

// ------------------- PREVIEWS -------------------

@Preview(name = "EventPulse Full App Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun EventPulseAppPreview() {
    EventPulseTheme {
        EventPulseApp()
    }
}

@Preview(name = "Cyber Bottom Navigation Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun CyberBottomNavigationPreview() {
    EventPulseTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            CyberBottomNavigation(
                currentRoute = Screen.Home.route,
                onNavigateToRoute = {}
            )
        }
    }
}

@Preview(name = "Nav Item Selected Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun NavItemPreview() {
    EventPulseTheme {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.padding(16.dp)) {
            NavItem(screen = Screen.Home, isSelected = true, onClick = {})
            NavItem(screen = Screen.Schedule, isSelected = false, onClick = {})
        }
    }
}
