package com.example.urbaneye.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.urbaneye.uidesign.Auth.AuthScreen
import com.example.urbaneye.uidesign.Auth.SplashScreen
import com.example.urbaneye.uidesign.dashboard.DashboardScreen
import com.example.urbaneye.uidesign.complaint.ComplaintScreen
import com.example.urbaneye.ui.map.MapScreen
import com.example.urbaneye.uidesign.Auth.PermissionScreen
import com.example.urbaneye.uidesign.camera.CameraScreen
import com.example.urbaneye.ui.tracking.TrackingScreen
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.urbaneye.ui.tracking.ComplaintDetailsScreen
import com.example.urbaneye.ui.support.SupportScreen
import com.example.urbaneye.ui.admin.AdminDashboard

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        // Splash
        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }
        composable(Screen.Permission.route) {

            PermissionScreen(navController = navController)
        }
        // Authentication (Login + Signup)
        composable(Screen.Login.route) {
            AuthScreen(navController)
        }
        composable(
            Screen.AdminDashboard.route
        ){

            AdminDashboard()

        }
        // Dashboard
        composable(Screen.Dashboard.route) {

            DashboardScreen(

                onNavigate = { route ->

                    if (route == Screen.Login.route) {

                        navController.navigate(route) {

                            popUpTo(0) {

                                inclusive = true

                            }

                            launchSingleTop = true

                        }

                    } else {

                        navController.navigate(route)

                    }

                }

            )

        }
        // Register Complaint
        composable(Screen.Complaint.route) {
            ComplaintScreen(
                navController = navController
            )
        }

        // Complaint Tracking
        composable(Screen.Tracking.route) {

            TrackingScreen(

                navController = navController

            )

        }
        composable(

            route = Screen.ComplaintDetails.route,

            arguments = listOf(

                navArgument("complaintId") {

                    type = NavType.StringType

                }

            )

        ) {

            val complaintId =

                it.arguments?.getString("complaintId") ?: ""

            ComplaintDetailsScreen(

                navController = navController,

                complaintId = complaintId

            )

        }

        // Notifications
        composable(Screen.Notifications.route) {
            Text("Notifications Screen")
        }

        // Smart City Map
        // Smart City Map
        composable(Screen.Map.route) {

            MapScreen(

                navController = navController

            )

        }

        // Heat Map
        composable(

            Screen.Support.route

        ) {

            SupportScreen()

        }

        // AI Assistant
        composable(Screen.AI.route) {
            Text("AI Assistant Screen")
        }
        composable(Screen.Camera.route) {

            CameraScreen(

                navController = navController

            )

        }

    }

}