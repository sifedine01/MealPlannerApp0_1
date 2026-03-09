package com.sifedin.mealplanner.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.sifedin.mealplanner.data.dao.RecipeDao
import com.sifedin.mealplanner.data.entity.Recipe

@Database(
    entities = [Recipe::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun recipeDao(): RecipeDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "meal_planner_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
