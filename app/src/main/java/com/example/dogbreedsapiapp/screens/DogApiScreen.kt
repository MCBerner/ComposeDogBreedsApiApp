@file:OptIn(ExperimentalMaterialApi::class)

package com.example.dogbreedsapiapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Card
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dogbreedsapiapp.model.DogViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogApiScreen(
    viewModel: DogViewModel = viewModel(),
    onClickCard: (String)-> Unit,
    onFavoriteClick: () -> Unit
) {
    val dogBreeds by viewModel.dogBreeds.collectAsState()

    Scaffold(
        topBar = {
            MyDogApiBar()
        },
        floatingActionButtonPosition = FabPosition.End,
        floatingActionButton = {
            FloatingActionButton(
                onClick = {onFavoriteClick()},
                modifier = Modifier.padding(bottom = 75.dp)) {
                Icon(imageVector = Icons.Filled.Favorite, contentDescription = "favorite")
            }
        }
    ) {padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(dogBreeds.toList()) { (breed, subBreeds) ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    elevation = 4.dp,
                    onClick = {onClickCard(breed)},
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = breed, style = MaterialTheme.typography.titleLarge,
                            color = Color.Black)
                        if (subBreeds.isNotEmpty()) {
                            Text(text = "Sub-breeds: ${subBreeds.joinToString()}",
                                    color = Color.Blue
                            )
                        }
                    }
                }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyDogApiBar() {
    TopAppBar(
        title = {
            Text(
                text = "Dog breeds",
                fontSize = 24.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        },
    )
}