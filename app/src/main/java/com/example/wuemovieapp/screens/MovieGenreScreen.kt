package com.example.wuemovieapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.wuemovieapp.R
import com.example.wuemovieapp.components.MovieInfoCard
import com.example.wuemovieapp.data.models.MovieInfoCardModel


@Composable
fun MovieGenreScreen(
    movies: List<MovieInfoCardModel>?,
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues = PaddingValues(8.dp),
    onCardClick: (String) -> Unit = {},
    noResult: Boolean = false
) {
    movies?.let{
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

    if (movies == null && noResult) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    painter = painterResource(R.drawable.search_icon),
                    contentDescription = "Search Icon",
                    tint = Color.White,
                    modifier = Modifier
                        .size(75.dp)
                        .padding(bottom = 16.dp)
                )
                Text(
                    text = "No Results Found",
                    style = MaterialTheme.typography.labelMedium.copy(fontSize = 18.sp),
                    color = Color.White
                )
            }
        }
    }
}