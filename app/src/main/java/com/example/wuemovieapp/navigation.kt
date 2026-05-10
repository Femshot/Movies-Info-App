package com.example.wuemovieapp

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.wuemovieapp.screens.MovieDetailsScreen


@Composable
fun WueMovieApp(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "Home",
        modifier = modifier
    ) {
        composable("Home") {
            WueMovieMainScreens(
                onCardClick = {
                    navController.navigate("MovieDetails/$it") {
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }

        composable(
            route = "MovieDetails/{movieId}",
            arguments = listOf(navArgument("movieId") { type = NavType.StringType })
        ) {
            MovieDetailsScreen(
                movieId = it.arguments?.getString("movieId") ?: ""
            )
        }
    }
}