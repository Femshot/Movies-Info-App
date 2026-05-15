package com.example.wuemovieapp.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.wuemovieapp.R
import com.example.wuemovieapp.ui.theme.WueGrey


@Composable
fun MovieInfoCard(
    posterUrl: String,
    title: String,
    duration: Int,
    genres: List<String>,
    id: String,
    modifier: Modifier = Modifier,
    onClick: (String) -> Unit = {}
) {
    Card(
        modifier = modifier
            .height(220.dp)
            .fillMaxWidth()
            .clickable(
                onClick = { onClick(id) }
            )
        ,
        colors = CardDefaults.cardColors(
            containerColor = WueGrey
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .clip(CardDefaults.shape)
        ) {
            AsyncImage(
                model = posterUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                placeholder = painterResource(R.drawable.outline_nest_protect_24),
                modifier = Modifier
                    .weight(1f)
                    .clip(CardDefaults.shape)
            )
            MovieOverviewDetails(
                movieTitle = title,
                movieDuration = duration,
                movieGenres = genres,
                modifier = Modifier
                    .weight(1f)
            )
        }
    }
}


@Composable
fun MovieOverviewDetails(
    movieTitle: String,
    movieDuration: Int,
    movieGenres: List<String>,
    modifier: Modifier = Modifier
) {
    val movieGenresAsString = movieGenres.joinToString(", ")

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
      modifier = modifier
          .padding(horizontal = 4.dp, vertical = 8.dp)
    ) {
        Text(
            text = movieTitle,
            style = MaterialTheme.typography.headlineSmall,
            color = Color.White
        )
        Text(
            text = movieDuration.secondsToHrs(),
            style = MaterialTheme.typography.titleMedium,
            color = Color.White
        )

        Text(
            text = movieGenresAsString,
            style = MaterialTheme.typography.titleMedium,
            color = Color.Yellow
        )
    }
}


fun Int.secondsToHrs(): String {
    val hrs = this / 3600
    val mins = (this % 3600) / 60

    return "${hrs}hr(s) ${if (mins > 0) "${mins}min(s)" else ""}"
}

