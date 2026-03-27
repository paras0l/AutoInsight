package com.autohub.app.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.autohub.app.presentation.ui.auth.LoginScreen
import com.autohub.app.presentation.ui.car.CarDetailScreen
import com.autohub.app.presentation.ui.car.CarScreen
import com.autohub.app.presentation.ui.car.CarARScreen
import com.autohub.app.presentation.ui.community.CommunityScreen
import com.autohub.app.presentation.ui.community.PostDetailScreen
import com.autohub.app.presentation.ui.home.HomeScreen
import com.autohub.app.presentation.ui.news.NewsDetailScreen
import com.autohub.app.presentation.ui.news.NewsScreen
import com.autohub.app.presentation.ui.profile.ProfileScreen
import com.autohub.app.presentation.ui.qanda.QAndAScreen
import com.autohub.app.presentation.ui.settings.SettingsScreen
import com.autohub.app.presentation.ui.feedback.FeedbackScreen
import com.autohub.app.presentation.ui.creation.CreationCenterScreen
import com.autohub.app.presentation.ui.favorites.FavoritesScreen
import com.autohub.app.presentation.ui.history.BrowseHistoryScreen
import com.autohub.app.presentation.ui.notifications.NotificationsScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object News : Screen("news")
    object NewsDetail : Screen("news/{newsId}")
    object QAndA : Screen("qanda")
    object Car : Screen("car")
    object CarDetail : Screen("car/{carId}")
    object CarAR : Screen("car/{carId}/ar")
    object Community : Screen("community")
    object PostDetail : Screen("post/{postId}")
    object Profile : Screen("profile")
    object Settings : Screen("settings")
    object Feedback : Screen("feedback")
    object CreationCenter : Screen("creation")
    object Favorites : Screen("favorites")
    object BrowseHistory : Screen("browse_history")
    object Notifications : Screen("notifications")
    object Login : Screen("login")

    companion object {
        fun newsDetail(newsId: String) = "news/$newsId"
        fun carDetail(carId: Int) = "car/$carId"
        fun carAR(carId: Int) = "car/$carId/ar"
        fun postDetail(postId: String) = "post/$postId"
    }
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToNews = { navController.navigate(Screen.News.route) },
                onNavigateToQAndA = { navController.navigate(Screen.QAndA.route) },
                onNavigateToCar = { navController.navigate(Screen.Car.route) },
                onNavigateToCommunity = { navController.navigate(Screen.Community.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToNewsDetail = { newsId -> navController.navigate(Screen.newsDetail(newsId)) },
                onNavigateToCarDetail = { carId -> navController.navigate(Screen.carDetail(carId)) },
                onSearchClick = { }
            )
        }
        composable(Screen.News.route) {
            NewsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToQAndA = { navController.navigate(Screen.QAndA.route) },
                onNavigateToCar = { navController.navigate(Screen.Car.route) },
                onNavigateToCommunity = { navController.navigate(Screen.Community.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToNewsDetail = { newsId ->
                    navController.navigate(Screen.newsDetail(newsId))
                }
            )
        }
        composable(
            route = Screen.NewsDetail.route,
            arguments = listOf(navArgument("newsId") { type = NavType.StringType })
        ) {
            NewsDetailScreen(
                newsId = it.arguments?.getInt("newsId") ?: 0,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.QAndA.route) {
            QAndAScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToNews = { navController.navigate(Screen.News.route) },
                onNavigateToQAndA = { },
                onNavigateToCar = { navController.navigate(Screen.Car.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) }
            )
        }
        composable(Screen.Car.route) {
            CarScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToNews = { navController.navigate(Screen.News.route) },
                onNavigateToQAndA = { navController.navigate(Screen.QAndA.route) },
                onNavigateToCommunity = { navController.navigate(Screen.Community.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToCarDetail = { carId ->
                    navController.navigate(Screen.carDetail(carId))
                }
            )
        }
        composable(
            route = Screen.CarDetail.route,
            arguments = listOf(navArgument("carId") { type = NavType.StringType })
        ) {
            val carId = it.arguments?.getInt("carId") ?: 0
            CarDetailScreen(
                carId = carId,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToAR = { navController.navigate(Screen.carAR(carId)) }
            )
        }
        composable(
            route = Screen.CarAR.route,
            arguments = listOf(navArgument("carId") { type = NavType.StringType })
        ) {
            CarARScreen(
                onNavigateBack = { navController.popBackStack() },
                carName = "宝马 3系"
            )
        }
        composable(Screen.Community.route) {
            CommunityScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToNews = { navController.navigate(Screen.News.route) },
                onNavigateToQAndA = { navController.navigate(Screen.QAndA.route) },
                onNavigateToCar = { navController.navigate(Screen.Car.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToPostDetail = { postId ->
                    navController.navigate(Screen.postDetail(postId))
                }
            )
        }
        composable(
            route = Screen.PostDetail.route,
            arguments = listOf(navArgument("postId") { type = NavType.StringType })
        ) {
            PostDetailScreen(
                postId = it.arguments?.getInt("postId") ?: 0,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToNews = { navController.navigate(Screen.News.route) },
                onNavigateToQAndA = { navController.navigate(Screen.QAndA.route) },
                onNavigateToCar = { navController.navigate(Screen.Car.route) },
                onNavigateToCommunity = { navController.navigate(Screen.Community.route) },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route)
                },
                onNavigateToCreation = {
                    navController.navigate(Screen.CreationCenter.route)
                },
                onNavigateToFeedback = {
                    navController.navigate(Screen.Feedback.route)
                },
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                },
                onNavigateToFavorites = {
                    navController.navigate(Screen.Favorites.route)
                },
                onNavigateToHistory = {
                    navController.navigate(Screen.BrowseHistory.route)
                },
                onNavigateToNotifications = {
                    navController.navigate(Screen.Notifications.route)
                }
            )
        }
        composable(Screen.Settings.route) {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Feedback.route) {
            FeedbackScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.CreationCenter.route) {
            CreationCenterScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Favorites.route) {
            FavoritesScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.BrowseHistory.route) {
            BrowseHistoryScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Notifications.route) {
            NotificationsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateBack = { navController.popBackStack() },
                onLoginSuccess = {
                    navController.popBackStack()
                }
            )
        }
    }
}
