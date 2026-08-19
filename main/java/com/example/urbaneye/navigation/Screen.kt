package com.example.urbaneye.navigation

sealed class Screen(val route: String) {

    object Splash : Screen("splash")

    object Permission : Screen("permission")

    object Login : Screen("login")

    object Dashboard : Screen("dashboard")

    object Complaint : Screen("complaint")

    object Tracking : Screen("tracking")

    object Notifications : Screen("notifications")

    object Map : Screen("map")

    object Camera : Screen("camera")

    object Support : Screen("support")

    object AI : Screen("ai")

    object AdminDashboard : Screen(
        "admin_dashboard"
    )

    object ComplaintDetails : Screen("complaint_details/{complaintId}") {

        fun createRoute(

            complaintId: String

        ) = "complaint_details/$complaintId"

    }


}