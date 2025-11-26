package com.example.dogbreedsapiapp.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dogbreedsapiapp.model.DogImagesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogFavoritePicturesScreen(
    viewModel: DogImagesViewModel = viewModel(),
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit,
    errorMessage: String? = null,
) {
    val likedImages by viewModel.likedImages.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            DogFavoriteTopBar(
                onBackClick = onBackClick
            )
        }
    ) { innerPadding ->
        Column(modifier = modifier.padding(paddingValues = innerPadding)) {
            if (errorMessage != null) {
                Text(
                    text = "Problem: $errorMessage",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(16.dp)
                    )
            }
            Row(modifier = Modifier.padding(8.dp),
                verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { newQuery ->
                        searchQuery = newQuery
                        viewModel.filterByImage(newQuery)
                    },
                    label = { Text("Search image") },
                    modifier = Modifier.weight(1f)
                )
                Button(
                    onClick = { viewModel.filterByImage(searchQuery) },
                    modifier = Modifier.padding(8.dp)
                ) {
                    Text("Search")
                }
            }
            if (likedImages.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No favorites images at the moment.",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }

            } else {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 128.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(likedImages, key = { it.url }) { dogImage ->
                        DogImageCard(
                            dogImage = dogImage,
                            onLikeClick = { viewModel.likeImage(dogImage.url) },
                            onImageClick = {}
                        )
                    }
                }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogFavoriteTopBar(onBackClick: () -> Unit) {
    TopAppBar(
        title = {
            Text(
                text = "Dog favorites",
                fontSize = 24.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
        }
    )
}

