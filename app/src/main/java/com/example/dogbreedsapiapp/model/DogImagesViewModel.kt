package com.example.dogbreedsapiapp.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dogbreedsapiapp.repository.DogApiService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class DogImagesViewModel : ViewModel() {
    private val _dogImages = MutableStateFlow<List<DogImage>>(emptyList())
    val dogImages: StateFlow<List<DogImage>> = _dogImages
    private val _likedImages = MutableStateFlow<List<DogImage>>(emptyList())
    val likedImages: StateFlow<List<DogImage>> = _likedImages
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    init {
        fetchDogImages()
    }
    private fun fetchDogImages() {
        viewModelScope.launch {
            try {
                val retrofit = Retrofit.Builder()
                    .baseUrl("https://dog.ceo/api/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
                val service = retrofit.create(DogApiService::class.java)
                val response = service.getHoundImages()
                _dogImages.value = response.message.map { url ->
                    val breedName = url.split("/")[4]
                        .replace("_", " ")
                        .replaceFirstChar {it.titlecase() }

                    DogImage(url = url, breed = breedName)
                }
            } catch (e: Exception) {
                _errorMessage.value = "Failed to fetch images: ${e.message}"
            }
        }
    }

    fun likeImage(imageUrl: String) {
        _dogImages.value = _dogImages.value.map { image ->
            if (image.url == imageUrl) {
                image.copy(isLiked = !image.isLiked)
            } else
                image
        }
        val updatedDogImages = _dogImages.value
        val likedImage = updatedDogImages.find { it.url == imageUrl }

        if (likedImage != null) {
            if (likedImage.isLiked) {
                if (!_likedImages.value.any { it.url == imageUrl }) {
                    _likedImages.value = _likedImages.value + likedImage
                }
            }
        } else {
            _likedImages.value = _likedImages.value.filter { it.url == imageUrl }
        }
    }
    fun filterByImage(dogImageFragment: String) {
        if (dogImageFragment.isEmpty()) {
            _likedImages.value = _dogImages.value.filter { it.isLiked }
        } else {
            _likedImages.value = _dogImages.value.filter {
                it.isLiked && it.url.contains(dogImageFragment, ignoreCase = true)
            }
        }
    }
}