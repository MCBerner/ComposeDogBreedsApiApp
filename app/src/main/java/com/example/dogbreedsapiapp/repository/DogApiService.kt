package com.example.dogbreedsapiapp.repository

import com.example.dogbreedsapiapp.model.DogApiResponse
import com.example.dogbreedsapiapp.model.DogImagesResponse
import retrofit2.http.GET

interface DogApiService {
    @GET("breeds/list/all")
    suspend fun getAllBreeds(): DogApiResponse
    @GET("breed/hound/images")
    suspend fun getHoundImages(): DogImagesResponse
}
