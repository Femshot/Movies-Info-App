package com.example.wuemovieapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.wuemovieapp.R
import com.example.wuemovieapp.data.datasource.moviePosters
import com.example.wuemovieapp.ui.theme.WUEMovieAppTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllMoviesScreen(
    moviePostersUrls: List<String>?,
    modifier: Modifier = Modifier,
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        moviePostersUrls?.let {
            val posterSize = moviePostersUrls.size
            val topRowEndIndex = if (posterSize >= 20) 20 else posterSize - 1
            val firstCarouselStartIndex = if (posterSize > (topRowEndIndex)) topRowEndIndex else 0
            val firstCarouselEndIndex = if (posterSize >= 35) 35 else posterSize - 1
            val secondCarouselStartIndex = if (posterSize > (firstCarouselEndIndex)) firstCarouselEndIndex else 0
            val secondCarouselEndIndex = if (posterSize >= 50) 50 else posterSize - 1

            Text(
                text = "Coming Soon",
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White
            )
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .weight(1.5f)
                    .padding(4.dp)
                    .fillMaxWidth()
            ) {
                items(items = it.subList(0, topRowEndIndex)) { posterUrl ->
                    AsyncImage(
                        model = posterUrl,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxHeight()
                            .width(300.dp),
                        contentScale = ContentScale.Crop,
                        placeholder = painterResource(R.drawable.outline_nest_protect_24)
                    )
                }
            }
            CarouselViews(
                moviePostersUrls = it.subList(firstCarouselStartIndex, firstCarouselEndIndex),
                modifier = Modifier
                    .weight(1f)
                    .padding(4.dp)
            )
            CarouselViews(
                moviePostersUrls = it.subList(secondCarouselStartIndex, secondCarouselEndIndex),
                sectionTitle = "Blockbusters",
                modifier = Modifier
                    .weight(1f)
                    .padding(4.dp)
            )
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarouselViews(
    moviePostersUrls: List<String>,
    modifier: Modifier = Modifier,
    sectionTitle: String = "Trending"
) {
    Column(
        modifier = modifier
    ) {
        Text(
            text = sectionTitle,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White
        )
        HorizontalMultiBrowseCarousel(
            state = rememberCarouselState { moviePostersUrls.size },
            preferredItemWidth = 200.dp,
            modifier = Modifier
            ,
            itemSpacing = 8.dp,
            contentPadding = PaddingValues(8.dp)
        ) {
            AsyncImage(
                model = moviePostersUrls[it],
                contentDescription = null,
                modifier = Modifier
                    .maskClip(RoundedCornerShape(8.dp))
                ,
                contentScale = ContentScale.Crop,
                placeholder = painterResource(R.drawable.outline_nest_protect_24)
            )
        }
    }
}


//@Preview(backgroundColor = 0xFF070707, showBackground = true)
@Composable
private fun CarouselPreview() {
    WUEMovieAppTheme(
        dynamicColor = false
    ) {
        AllMoviesScreen(
            moviePostersUrls = moviePosters
        )
    }
}