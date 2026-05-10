package com.example.wuemovieapp.screens

import android.net.http.HttpException
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.wuemovieapp.data.MoviesApi
import com.example.wuemovieapp.data.TAG
import com.example.wuemovieapp.data.models.TitlesResponse
import java.io.IOException


@Composable
fun MovieDetailsScreen(
    movieId: String,
    modifier: Modifier = Modifier
) {
    var movieDetails by remember { mutableStateOf<TitlesResponse.Title?>(null) }
    LaunchedEffect(movieId) {
        try {
            movieDetails = MoviesApi.getMovie(movieId = movieId)
        } catch (e: IOException) {
            // Handle network error
            Log.d(TAG, "IOException:  ${e.message}")
        } catch (e: HttpException) {
            // Handle API error
            Log.d(TAG, "HttpException:  ${e.message}")
        } catch (e: Exception) {
            // Handle other exceptions
            Log.d(TAG, "Exception:  ${e.message}")
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = Color.Black)
        ,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        movieDetails?.let {
            Text(
                text = it.primaryTitle,
                style = MaterialTheme.typography.displayLarge,
                color = Color.Yellow
            )
        }
    }
}