package com.example.recipefinderapp.data.remote

import com.example.recipefinderapp.data.model.MealResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("search.php")
    suspend fun searchMeal(
        @Query("q")query: String
    ): MealResponse
}