package app.mealmemo.domain.repository

import app.mealmemo.domain.model.MealEntry
import kotlinx.coroutines.flow.Flow

interface MealRepository {
    fun observeAllMeals(): Flow<List<MealEntry>>
    fun observeMealsBetween(fromMillis: Long, toMillis: Long): Flow<List<MealEntry>>
    suspend fun getMealById(entryId: Long): MealEntry?
    suspend fun saveMeal(meal: MealEntry): Long
    suspend fun deleteMeal(mealId: Long)
}