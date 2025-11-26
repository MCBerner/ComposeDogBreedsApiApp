package com.example.dogbreedsapiapp.model

data class DogApiResponse(
    val message: Map<String, List<String>>,
    val status: String
)