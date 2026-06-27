package com.example.julioflores_labo06_00018824.data.remote


import com.example.julioflores_labo06_00018824.data.model.Meals
import retrofit2.http.GET

interface ApiService {

    @GET("https://www.themealdb.com/api/json/v1/1/search.php?s=")
    suspend fun getMeals(): Meals

}