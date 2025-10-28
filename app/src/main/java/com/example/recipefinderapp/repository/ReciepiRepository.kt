package com.example.recipefinderapp.repository

import com.example.recipefinderapp.data.remote.RetrofitInstance

class ReciepiRepository {
    suspend fun searchMeal(query: String) = RetrofitInstance.api.searchMeal(query)
}