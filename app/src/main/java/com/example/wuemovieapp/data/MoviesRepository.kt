package com.example.wuemovieapp.data

import com.example.wuemovieapp.data.models.TitlesResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


private const val BASE_URL = "https://api.imdbapi.dev/"
const val TAG = "WUEMovies"

private val retrofit = Retrofit.Builder()
    .addConverterFactory(GsonConverterFactory.create())
    .baseUrl(BASE_URL)
    .build()

object MoviesApi {
    val retrofitService: MovieApiService by lazy {
        retrofit.create(MovieApiService::class.java)
    }

    suspend fun getTitles(genre: String? = null): TitlesResponse {
        return retrofitService.getTitles(genres = genre)
    }

    suspend fun getMovie(movieId: String): TitlesResponse.Title {
        return retrofitService.getMovie(movieId)
    }

    suspend fun searchMovie(title: String): TitlesResponse {
        return retrofitService.searchTitles(title)
    }
}