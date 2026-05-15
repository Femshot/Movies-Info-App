package com.example.wuemovieapp

import android.os.Build
import androidx.annotation.RequiresExtension
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import com.example.wuemovieapp.components.CustomIconButton
import com.example.wuemovieapp.components.SearchBar
import com.example.wuemovieapp.components.TopBar
import com.example.wuemovieapp.data.datasource.movieGenres
import com.example.wuemovieapp.screens.AllMoviesScreen
import com.example.wuemovieapp.screens.MovieGenreScreen
import com.example.wuemovieapp.screens.MoviesScreensViewmodel
import com.example.wuemovieapp.ui.theme.WUEMovieAppTheme
import com.example.wuemovieapp.ui.theme.WueYellow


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
        modifier = modifier,
        topBar = {
            TopBar(
                selected = selected,
                onTabSelected = { selected = it },
                headers = movieGenres,
                searchComponent = {
                    SearchBar(
                        value = viewmodel.searchTitle,
                        onValueChange = viewmodel::onSearchTitleChange,
                        onImeAction = {
                            viewmodel.searchTitle()
                        },
                        trailingIcon = {
                            if (uiState.isSearch) {
                                CustomIconButton(
                                    iconResId = R.drawable.outline_cancel,
                                    iconDescription = "Filter",
                                    onCLick = {
                                        viewmodel.cancelSearch()
                                    }
                                )
                            } else {
                                CustomIconButton(
                                    iconResId = R.drawable.search_icon,
                                    iconDescription = "Search",
                                    onCLick = {
                                        viewmodel.searchTitle()
                                    }
                                )
                            }
                        }
                    )
                }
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
                        movies = if (uiState.isSearch) uiState.searchResultsTitles else uiState.actionGenreTitles,
                        paddingValues = innerPadding,
                        modifier = Modifier.fillMaxSize(),
                        onCardClick = onCardClick,
                        noResult = uiState.noResult
                    )
                }
                2 -> {
                    MovieGenreScreen(
                        movies = if (uiState.isSearch) uiState.searchResultsTitles else uiState.comedyGenreTitles,
                        paddingValues = innerPadding,
                        modifier = Modifier.fillMaxSize(),
                        onCardClick = onCardClick,
                        noResult = uiState.noResult
                    )
                }
                3 -> {
                    MovieGenreScreen(
                        movies = if (uiState.isSearch) uiState.searchResultsTitles else uiState.dramaGenreTitles,
                        paddingValues = innerPadding,
                        modifier = Modifier.fillMaxSize(),
                        onCardClick = onCardClick,
                        noResult = uiState.noResult
                    )
                }
                4 -> {
                    MovieGenreScreen(
                        movies = if (uiState.isSearch) uiState.searchResultsTitles else uiState.thrillerGenreTitles,
                        paddingValues = innerPadding,
                        modifier = Modifier.fillMaxSize(),
                        onCardClick = onCardClick,
                        noResult = uiState.noResult
                    )
                }
                5 -> {
                    MovieGenreScreen(
                        movies = if (uiState.isSearch) uiState.searchResultsTitles else uiState.animationGenreTitles,
                        paddingValues = innerPadding,
                        modifier = Modifier.fillMaxSize(),
                        onCardClick = onCardClick,
                        noResult = uiState.noResult
                    )
                }
                6 -> {
                    MovieGenreScreen(
                        movies = if (uiState.isSearch) uiState.searchResultsTitles else uiState.crimeGenreTitles,
                        paddingValues = innerPadding,
                        modifier = Modifier.fillMaxSize(),
                        onCardClick = onCardClick,
                        noResult = uiState.noResult
                    )
                }
                7 -> {
                    MovieGenreScreen(
                        movies = if (uiState.isSearch) uiState.searchResultsTitles else uiState.horrorGenreTitles,
                        paddingValues = innerPadding,
                        modifier = Modifier.fillMaxSize(),
                        onCardClick = onCardClick,
                        noResult = uiState.noResult
                    )
                }
            }

            if (uiState.iSLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(75.dp),
                    color = WueYellow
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