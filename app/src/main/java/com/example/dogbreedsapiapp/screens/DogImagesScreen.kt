package com.example.dogbreedsapiapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.dogbreedsapiapp.NavRoutes
import com.example.dogbreedsapiapp.model.DogImage
import com.example.dogbreedsapiapp.model.DogImagesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogImagesScreen(
    viewModel: DogImagesViewModel,
    onBackClick: () -> Unit
) {

    val dogImages by viewModel.dogImages.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    Scaffold(
        topBar = {
            DogImagesScreenTopBar(
                onBackClick = onBackClick
            )
        }
    ) { innerPadding ->
        if (errorMessage != null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ){
                Text(
                    text = errorMessage!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
        else if (dogImages.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ){
                CircularProgressIndicator()
            }
        }
        else {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 128.dp),
                modifier = Modifier.padding(innerPadding)
            ) {
                items(dogImages, key = { it.url }) { dogImage ->
                    DogImageCard(
                        dogImage = dogImage,
                        onLikeClick = { viewModel.likeImage(dogImage.url)},
                        onImageClick = { }
                    )
                }
            }
        }
    }
}
@Composable
fun DogImageCard(
    dogImage: DogImage,
    onLikeClick :() -> Unit,
    onImageClick: (String) -> Unit
){
    Card(
        modifier = Modifier
            .padding(4.dp)
            .fillMaxWidth()
            .aspectRatio(1f),
        elevation = CardDefaults.cardElevation(4.dp),
        onClick = { onImageClick(dogImage.url)}
    ) {
        Box(modifier = Modifier.fillMaxSize()){
            AsyncImage(
                model = dogImage.url,
                contentDescription = "Dog image",
                modifier = Modifier.fillMaxSize()
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.5f))
                    .padding(4.dp)

            ){
                Text(
                    text = dogImage.breed,
                    color = Color.White,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            IconButton(
                onClick = onLikeClick,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
                    .background(Color.White.copy(alpha = 0.7f), CircleShape)
            ){
                Icon(
                    imageVector = if (dogImage.isLiked ){
                        Icons.Filled.Favorite
                    }else {
                        Icons.Outlined.FavoriteBorder
                    },
                    contentDescription = "Like",
                    tint = if (dogImage.isLiked) Color .Red else Color.Gray
                )
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogImagesScreenTopBar(onBackClick: () -> Unit) {
    TopAppBar(
        title = {
            Text(
                text = "Dog images",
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
