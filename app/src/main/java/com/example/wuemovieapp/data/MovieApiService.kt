package com.example.wuemovieapp.data

import com.example.wuemovieapp.data.models.TitlesResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface MovieApiService{
    @GET("titles")
    suspend fun getTitles(
        @Query("types") types: String = "MOVIE",
        @Query("genres") genres: String? = null
    ): TitlesResponse

    @GET("titles/{titleId}")
    suspend fun getMovie(@Path("titleId") titleId: String): TitlesResponse.Title

    @GET("search/titles")
    suspend fun searchTitles(
        @Query("query") title: String,
        @Query("limit") limit: Int = 10
    ): TitlesResponse
}