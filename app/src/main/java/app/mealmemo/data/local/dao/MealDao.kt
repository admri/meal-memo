package app.mealmemo.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import app.mealmemo.data.local.entity.FoodItemEntity
import app.mealmemo.data.local.entity.MealEntryEntity
import app.mealmemo.data.local.entity.MealWithItems
import kotlinx.coroutines.flow.Flow

@Dao
interface MealDao {
    @Transaction
    @Query("SELECT * FROM meal_entries ORDER BY timestampMillis DESC")
    fun observeAllMeals(): Flow<List<MealWithItems>>

    @Transaction
    @Query(
        "SELECT * FROM meal_entries " +
            "WHERE timestampMillis >= :fromMillis AND timestampMillis < :toMillis " +
            "ORDER BY timestampMillis DESC"
    )
    fun observeMealsBetween(fromMillis: Long, toMillis: Long): Flow<List<MealWithItems>>

    @Transaction
    @Query("SELECT * FROM meal_entries WHERE id = :entryId")
    suspend fun getMealById(entryId: Long): MealWithItems?

    @Insert
    suspend fun insertMeal(meal: MealEntryEntity): Long

    @Update
    suspend fun updateMeal(meal: MealEntryEntity): Int

    @Insert
    suspend fun insertFoodItems(items: List<FoodItemEntity>)

    @Query("DELETE FROM food_items WHERE mealEntryId = :mealId")
    suspend fun deleteItemsForMeal(mealId: Long)

    @Query("DELETE FROM meal_entries WHERE id = :mealId")
    suspend fun deleteMealById(mealId: Long)

    @Transaction
    suspend fun saveMealWithItems(
        meal: MealEntryEntity,
        items: List<FoodItemEntity>,
    ): Long {
        val mealId = if (meal.id == 0L) {
            insertMeal(meal)
        } else {
            val updatedRows = updateMeal(meal)
            check(updatedRows > 0) { "Meal with id ${meal.id} does not exist" }
            meal.id
        }
        deleteItemsForMeal(mealId)
        if (items.isNotEmpty()) {
            insertFoodItems(items.map { it.copy(id = 0L, mealEntryId = mealId) })
        }
        return mealId
    }
}