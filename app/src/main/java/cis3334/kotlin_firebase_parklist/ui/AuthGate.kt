package cis3334.kotlin_firebase_parklist.ui

import androidx.compose.runtime.*
import androidx.navigation.NavHostController

@Composable
fun AuthGate(navController: NavHostController) {
    // Simulate authentication state. Later, this will come from AuthViewModel.
    // This isAuthenticated state is currently not effectively used due to AppNavHost changes.
    var isAuthenticated by remember { mutableStateOf(false) }

    if (isAuthenticated) {
        // User is logged in, show the main app content (ParkListScreen)
        ParkListScreen(navController = navController)
    } else {
        // User is not logged in, show the LoginScreen
        // The onLoginSuccess callback is removed as LoginScreen now uses NavController for navigation
        LoginScreen(navController = navController)
    }
}
