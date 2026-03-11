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
import com.autohub.app.presentation.ui.community.CommunityScreen
import com.autohub.app.presentation.ui.community.PostDetailScreen
import com.autohub.app.presentation.ui.home.HomeScreen
import com.autohub.app.presentation.ui.news.NewsDetailScreen
import com.autohub.app.presentation.ui.news.NewsScreen
import com.autohub.app.presentation.ui.profile.ProfileScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object News : Screen("news")
    object NewsDetail : Screen("news/{newsId}")
    object Car : Screen("car")
    object CarDetail : Screen("car/{carId}")
    object Community : Screen("community")
    object PostDetail : Screen("post/{postId}")
    object Profile : Screen("profile")
    object Login : Screen("login")

    companion object {
        fun newsDetail(newsId: Int) = "news/$newsId"
        fun carDetail(carId: Int) = "car/$carId"
        fun postDetail(postId: Int) = "post/$postId"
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
            arguments = listOf(navArgument("newsId") { type = NavType.IntType })
        ) {
            NewsDetailScreen(
                newsId = it.arguments?.getInt("newsId") ?: 0,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Car.route) {
            CarScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToNews = { navController.navigate(Screen.News.route) },
                onNavigateToCommunity = { navController.navigate(Screen.Community.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToCarDetail = { carId ->
                    navController.navigate(Screen.carDetail(carId))
                }
            )
        }
        composable(
            route = Screen.CarDetail.route,
            arguments = listOf(navArgument("carId") { type = NavType.IntType })
        ) {
            CarDetailScreen(
                carId = it.arguments?.getInt("carId") ?: 0,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Community.route) {
            CommunityScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToNews = { navController.navigate(Screen.News.route) },
                onNavigateToCar = { navController.navigate(Screen.Car.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToPostDetail = { postId ->
                    navController.navigate(Screen.postDetail(postId))
                }
            )
        }
        composable(
            route = Screen.PostDetail.route,
            arguments = listOf(navArgument("postId") { type = NavType.IntType })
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
                onNavigateToCar = { navController.navigate(Screen.Car.route) },
                onNavigateToCommunity = { navController.navigate(Screen.Community.route) },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route)
                }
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
