package com.sifedin.mealplanner.repository

import com.sifedin.mealplanner.data.dao.RecipeDao
import com.sifedin.mealplanner.data.entity.Recipe
import kotlinx.coroutines.flow.Flow

class RecipeRepository(private val dao: RecipeDao) {
    val allRecipes: Flow<List<Recipe>> = dao.getAllRecipes()

    suspend fun insert(recipe: Recipe) {
        dao.insertRecipe(recipe)
    }

    suspend fun update(recipe: Recipe) {
        dao.updateRecipe(recipe)
    }

    suspend fun delete(recipe: Recipe) {
        dao.deleteRecipe(recipe)
    }
}
