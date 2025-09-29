package cis3334.kotlin_firebase_parklist.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import cis3334.kotlin_firebase_parklist.ui.AddParkScreen
import cis3334.kotlin_firebase_parklist.ui.LoginScreen
import cis3334.kotlin_firebase_parklist.ui.ParkDetailScreen
import cis3334.kotlin_firebase_parklist.ui.ParkListScreen
import cis3334.kotlin_firebase_parklist.ui.SignUpScreen // Import SignUpScreen

object AppDestinations {
    const val LOGIN_ROUTE = "login"
    const val SIGN_UP_ROUTE = "signup" // Added sign up route
    const val PARK_LIST_ROUTE = "park_list"
    const val ADD_PARK_ROUTE = "add_park"
    const val PARK_DETAIL_ROUTE = "park_detail"
    const val PARK_ID_ARG = "parkId"
}

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = AppDestinations.LOGIN_ROUTE
    ) {
        composable(AppDestinations.LOGIN_ROUTE) {
            LoginScreen(navController = navController)
        }

        composable(AppDestinations.SIGN_UP_ROUTE) { // Added composable for SignUpScreen
            SignUpScreen(navController = navController)
        }

        composable(AppDestinations.PARK_LIST_ROUTE) {
            ParkListScreen(navController = navController)
        }

        composable(AppDestinations.ADD_PARK_ROUTE) {
            AddParkScreen(navController = navController)
        }

        composable(
            route = "${AppDestinations.PARK_DETAIL_ROUTE}/{${AppDestinations.PARK_ID_ARG}}",
            arguments = listOf(navArgument(AppDestinations.PARK_ID_ARG) { type = NavType.StringType })
        ) { backStackEntry ->
            val parkId = backStackEntry.arguments?.getString(AppDestinations.PARK_ID_ARG)
            ParkDetailScreen(navController = navController, parkId = parkId)
        }
    }
}
