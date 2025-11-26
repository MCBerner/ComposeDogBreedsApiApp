package com.example.dogbreedsapiapp.model

data class DogImage (
    var url: String,
    val breed: String,
    var isLiked: Boolean = false,
    var isUnliked: Boolean = false
)