package com.example.dogbreedsapiapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dogbreedsapiapp.model.DogImagesViewModel
import com.example.dogbreedsapiapp.model.DogViewModel
import com.example.dogbreedsapiapp.screens.DogApiScreen
import com.example.dogbreedsapiapp.screens.DogFavoritePicturesScreen
import com.example.dogbreedsapiapp.screens.DogImagesScreen
import com.example.dogbreedsapiapp.ui.theme.DogBreedsApiAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DogBreedsApiAppTheme {
                MainScreen()
            }
        }
    }
}
@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()
    val dogImagesViewModel: DogImagesViewModel = viewModel()

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = NavRoutes.DogApiScreen.route
    )
    {
        composable(NavRoutes.DogApiScreen.route) {
            val viewModel: DogViewModel = viewModel()
            DogApiScreen(
                viewModel = viewModel,
                onFavoriteClick = { navController.navigate(NavRoutes.DogFavoritePicturesScreen.route) },
                onClickCard = { breed ->
                    navController.navigate(
                        NavRoutes.DogImagesScreen.createRoute(breed)
                    )
                }
            )
        }
        composable(
            route = NavRoutes.DogImagesScreen.route) {
            DogImagesScreen(
                viewModel = dogImagesViewModel,
                onBackClick = { navController.popBackStack()
                }
            )
        }
        composable(NavRoutes.DogFavoritePicturesScreen.route) {
            DogFavoritePicturesScreen(
                onBackClick = { navController.popBackStack() },
                viewModel = dogImagesViewModel,
                errorMessage = dogImagesViewModel.errorMessage.collectAsState().value
            )
        }
    }
}

