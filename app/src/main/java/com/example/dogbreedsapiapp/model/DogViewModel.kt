package com.example.dogbreedsapiapp.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dogbreedsapiapp.repository.DogApiService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class DogViewModel : ViewModel() {
    private val _dogBreeds = MutableStateFlow<Map<String, List<String>>>(emptyMap())
    val dogBreeds: StateFlow<Map<String, List<String>>> = _dogBreeds
    init{ fetchDogBreeds()
    }
    private fun fetchDogBreeds() {
        viewModelScope.launch {
            try{
                val retrofit = Retrofit.Builder()
                    .baseUrl("https://dog.ceo/api/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
                val service = retrofit.create(DogApiService::class.java)
                val response = service.getAllBreeds()
                _dogBreeds.value =response.message
            }catch (e: Exception) {
            }
        }
    }
}