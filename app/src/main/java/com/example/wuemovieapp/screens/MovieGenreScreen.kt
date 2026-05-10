package com.example.wuemovieapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.wuemovieapp.components.MovieInfoCard
import com.example.wuemovieapp.data.models.MovieInfoCardModel


@Composable
fun MovieGenreScreen(
    movies: List<MovieInfoCardModel>,
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues = PaddingValues(8.dp),
    onCardClick: (String) -> Unit = {}
) {
    LazyColumn(
        modifier = modifier
            .padding(horizontal = 8.dp),
        contentPadding = paddingValues,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items = movies) {
            MovieInfoCard(
                posterUrl = it.posterUrl,
                title = it.title,
                duration = it.duration,
                genres = it.genres,
                id = it.movieId,
                onClick = onCardClick
            )
        }
    }
}