package com.example.julioflores_labo06_00018824.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.julioflores_labo06_00018824.viewmodel.MealViewModel
import coil3.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip

@Composable
fun MealScreens(viewModel: MealViewModel = viewModel()) {
    LaunchedEffect(Unit) {
        viewModel.loadMeals()
    }

    when {

        viewModel.isLoading -> {

            CircularProgressIndicator()
        }

        else -> {

            LazyColumn {

                items(viewModel.meals) { meal ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            AsyncImage(
                                model = meal.strMealThumb,
                                contentDescription = meal.strMeal,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp)
                                    .clip(RoundedCornerShape(12.dp)),
                                contentScale = ContentScale.Crop
                            )

                            Spacer(modifier = Modifier.padding(6.dp))

                            Text(
                                text = meal.strMeal,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = "ID: ${meal.idMeal}",
                                style = MaterialTheme.typography.bodySmall
                            )

                            Text(
                                text = "Categoría: ${meal.strCategory}",
                                style = MaterialTheme.typography.bodyMedium
                            )

                                                    }
                    }
                }
            }
        }
    }
}