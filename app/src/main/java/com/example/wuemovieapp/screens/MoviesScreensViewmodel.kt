package com.example.wuemovieapp.screens

import android.net.http.HttpException
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresExtension
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wuemovieapp.data.MoviesApi
import com.example.wuemovieapp.data.TAG
import com.example.wuemovieapp.data.datasource.movieGenres
import com.example.wuemovieapp.data.models.MovieInfoCardModel
import com.example.wuemovieapp.data.models.TitlesResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException


@RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
class MoviesScreensViewmodel: ViewModel() {
    val moviesApi: MoviesApi = MoviesApi
    private val _uiState = MutableStateFlow(MoviesScreenUiState())
    val uiState = _uiState.asStateFlow()


    init {
        getTitles()
        movieGenres.subList(1, movieGenres.size).forEach {
            getGenreTitles(it)
        }
    }

    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    fun getTitles() {
        viewModelScope.launch {
            try {
                val response = moviesApi.getTitles()
                Log.d(TAG, "Response: ${response.titles.size}")
                _uiState.update {
                    it.copy(
                        titlePosters = response.titles.map { title ->
                            title.primaryImage.url
                        }
                    )
                }
            } catch (e: IOException) {
                // Handle network error
                Log.d(TAG, "IOException:  ${e.message}")
            } catch (e: HttpException) {
                // Handle API error
                Log.d(TAG, "HttpException:  ${e.message}")
            } catch (e: Exception) {
                // Handle other exceptions
                Log.d(TAG, "Exception:  ${e.message}")
            } finally {
                _uiState.update {
                    it.copy(
                        iSLoading = false
                    )
                }
            }
        }
    }

    fun getGenreTitles(genre: String) {
        var genreTitles: List<MovieInfoCardModel> = emptyList()
        _uiState.update {
            it.copy(
                iSLoading = true
            )
        }

        viewModelScope.launch {
            try {
                val response: TitlesResponse? = moviesApi.getTitles(genre = genre)
                Log.d(TAG, "Response: ${response?.titles?.size}")
                genreTitles = response?.titles?.subList(0, 15)?.map { title ->
                    MovieInfoCardModel(
                        posterUrl = title.primaryImage.url,
                        title = title.primaryTitle,
                        duration = title.runtimeSeconds,
                        genres = title.genres,
                        movieId = title.id
                    )
                } ?: emptyList()
            } catch (e: IOException) {
                // Handle network error
                Log.d(TAG, "IOException:  ${e.message}")
            } catch (e: HttpException) {
                // Handle API error
                Log.d(TAG, "HttpException:  ${e.message}")
            } catch (e: Exception) {
                // Handle other exceptions
                Log.d(TAG, "Exception:  ${e.message}")
            } finally {
                when (genre) {
                    "Action" -> _uiState.update {
                        it.copy(
                            actionGenreTitles = genreTitles,
                            iSLoading = false
                        )
                    }
                    "Comedy" -> _uiState.update {
                        it.copy(
                            comedyGenreTitles = genreTitles,
                            iSLoading = false
                        )
                    }
                    "Drama" -> _uiState.update {
                        it.copy(
                            dramaGenreTitles = genreTitles,
                            iSLoading = false
                        )
                    }
                    "Thriller" -> _uiState.update {
                        it.copy(
                            thrillerGenreTitles = genreTitles,
                            iSLoading = false
                        )
                    }
                    "Animation" -> _uiState.update {
                        it.copy(
                            animationGenreTitles = genreTitles,
                            iSLoading = false
                        )
                    }
                    "Crime" -> _uiState.update {
                        it.copy(
                            crimeGenreTitles = genreTitles,
                            iSLoading = false
                        )
                    }
                    "Horror" -> _uiState.update {
                        it.copy(
                            horrorGenreTitles = genreTitles,
                            iSLoading = false
                        )
                    }
                }
            }
        }
    }
}