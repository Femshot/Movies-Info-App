package com.example.wuemovieapp.navigation

import android.os.Build
import androidx.annotation.RequiresExtension
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.wuemovieapp.WueMovieMainScreens
import com.example.wuemovieapp.screens.MovieDetailsScreen


@RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
fun NavGraphBuilder.mainNavGraph(navController: NavController) {
    navigation(
        startDestination = "Home",
        route = "Main"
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