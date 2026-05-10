package com.example.wuemovieapp

import android.os.Build
import androidx.annotation.RequiresExtension
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.wuemovieapp.components.TopBar
import com.example.wuemovieapp.data.datasource.movieGenres
import com.example.wuemovieapp.screens.AllMoviesScreen
import com.example.wuemovieapp.screens.MovieGenreScreen
import com.example.wuemovieapp.screens.MoviesScreensViewmodel
import com.example.wuemovieapp.ui.theme.WUEMovieAppTheme


@RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
@Composable
fun WueMovieMainScreens(
    modifier: Modifier = Modifier,
    onCardClick: (String) -> Unit = {},
    viewmodel: MoviesScreensViewmodel = viewModel()
) {
    var selected by rememberSaveable() { mutableIntStateOf(0) }
    val uiState by viewmodel.uiState.collectAsState()

    Scaffold(
        modifier = modifier
            .statusBarsPadding()
        ,
        topBar = {
            TopBar(
                selected = selected,
                onTabSelected = { selected = it },
                headers = movieGenres
            )
        },
        containerColor = Color.Black
    ) { innerPadding ->
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .consumeWindowInsets(innerPadding)
                .padding(vertical = 8.dp)
        ) {
            when (selected) {
                0 -> {
                    AllMoviesScreen(
                        uiState.titlePosters,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
                1 -> {
                    MovieGenreScreen(
                        movies = uiState.actionGenreTitles ?: emptyList(),
                        paddingValues = innerPadding,
                        modifier = Modifier.fillMaxSize(),
                        onCardClick = onCardClick
                    )
                }
                2 -> {
                    MovieGenreScreen(
                        movies = uiState.comedyGenreTitles ?: emptyList(),
                        paddingValues = innerPadding,
                        modifier = Modifier.fillMaxSize(),
                        onCardClick = onCardClick
                    )
                }
                3 -> {
                    MovieGenreScreen(
                        movies = uiState.dramaGenreTitles ?: emptyList(),
                        paddingValues = innerPadding,
                        modifier = Modifier.fillMaxSize(),
                        onCardClick = onCardClick
                    )
                }
                4 -> {
                    MovieGenreScreen(
                        movies = uiState.thrillerGenreTitles ?: emptyList(),
                        paddingValues = innerPadding,
                        modifier = Modifier.fillMaxSize(),
                        onCardClick = onCardClick
                    )
                }
                5 -> {
                    MovieGenreScreen(
                        movies = uiState.animationGenreTitles ?: emptyList(),
                        paddingValues = innerPadding,
                        modifier = Modifier.fillMaxSize(),
                        onCardClick = onCardClick
                    )
                }
                6 -> {
                    MovieGenreScreen(
                        movies = uiState.crimeGenreTitles ?: emptyList(),
                        paddingValues = innerPadding,
                        modifier = Modifier.fillMaxSize(),
                        onCardClick = onCardClick
                    )
                }
                7 -> {
                    MovieGenreScreen(
                        movies = uiState.horrorGenreTitles ?: emptyList(),
                        paddingValues = innerPadding,
                        modifier = Modifier.fillMaxSize(),
                        onCardClick = onCardClick
                    )
                }
            }

            if (uiState.iSLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(100.dp),
                    color = Color.Yellow
                )
            }
        }
    }
}


@RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
@Preview
@Composable
private fun MovieMainScreensPrev() {
    WUEMovieAppTheme(
        dynamicColor = false
    ) {
        WueMovieMainScreens()
    }
}