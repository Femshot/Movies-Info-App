package com.example.wuemovieapp.screens

import com.example.wuemovieapp.data.models.MovieInfoCardModel


data class MoviesScreenUiState(
    val iSLoading: Boolean = true,
    val titlePosters: List<String>? = null,
    val actionGenreTitles: List<MovieInfoCardModel>? = null,
    val comedyGenreTitles: List<MovieInfoCardModel>? = null,
    val dramaGenreTitles: List<MovieInfoCardModel>? = null,
    val thrillerGenreTitles: List<MovieInfoCardModel>? = null,
    val animationGenreTitles: List<MovieInfoCardModel>? = null,
    val crimeGenreTitles: List<MovieInfoCardModel>? = null,
    val horrorGenreTitles: List<MovieInfoCardModel>? = null,
    val isSearch: Boolean = false,
    val noResult: Boolean = false,
    val searchResultsTitles: List<MovieInfoCardModel>? = null
)