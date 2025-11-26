package com.example.dogbreedsapiapp

sealed class NavRoutes (val route: String) {
    data object DogApiScreen : NavRoutes ("dogApiScreen")
    data object DogImagesScreen : NavRoutes ("dogImagesScreen/{breed}"){
        fun createRoute(breed: String) = "dogImagesScreen/$breed"
    }
    data object DogFavoritePicturesScreen : NavRoutes ("dogFavoritesPicturesScreen")
}