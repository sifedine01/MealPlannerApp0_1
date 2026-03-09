package com.sifedin.mealplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.sifedin.mealplanner.ui.navigation.AppNavigation
import com.sifedin.mealplanner.ui.theme.MealPlannerAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MealPlannerAppTheme {
                AppNavigation()
            }
        }
    }
}