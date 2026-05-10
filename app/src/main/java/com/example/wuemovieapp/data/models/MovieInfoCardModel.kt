package com.example.wuemovieapp.data.models


data class MovieInfoCardModel(
    val movieId: String,
    val posterUrl: String,
    val title: String,
    val duration: Int,
    val genres: List<String>
)