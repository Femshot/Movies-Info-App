package com.example.wuemovieapp.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.wuemovieapp.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarouselViews(
    moviePostersUrls: List<String?>?,
    modifier: Modifier = Modifier,
    sectionTitle: String = "Trending"
) {
    moviePostersUrls?.let {
        Column(
            modifier = modifier
        ) {
            Text(
                text = sectionTitle,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontSize = 18.sp
                ),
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
                moviePostersUrls[it]?.let { posterUrl ->
                    AsyncImage(
                        model = posterUrl,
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
    }
}