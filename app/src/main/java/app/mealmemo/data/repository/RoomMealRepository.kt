package app.mealmemo.data.repository

import app.mealmemo.data.local.dao.MealDao
import app.mealmemo.data.local.entity.FoodItemEntity
import app.mealmemo.data.local.entity.MealEntryEntity
import app.mealmemo.data.local.entity.MealWithItems
import app.mealmemo.domain.model.FoodCategory
import app.mealmemo.domain.model.FoodItem
import app.mealmemo.domain.model.MealEntry
import app.mealmemo.domain.model.MealType
import app.mealmemo.domain.model.NutritionSource
import app.mealmemo.domain.repository.MealRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RoomMealRepository(
    private val mealDao: MealDao
) : MealRepository {

    override fun observeAllMeals(): Flow<List<MealEntry>> =
        mealDao.observeAllMeals().map { list -> list.map { it.toDomain() } }

    override fun observeMealsBetween(fromMillis: Long, toMillis: Long): Flow<List<MealEntry>> =
        mealDao.observeMealsBetween(fromMillis, toMillis).map { list -> list.map { it.toDomain() } }

    override suspend fun getMealById(entryId: Long): MealEntry? =
        mealDao.getMealById(entryId)?.toDomain()

    override suspend fun saveMeal(meal: MealEntry): Long {
        val mealEntity = MealEntryEntity(
            id = meal.id,
            title = meal.title,
            mealType = meal.mealType?.name,
            timestampMillis = meal.timestampMillis,
            rawText = meal.rawText,
        )
        val itemEntities = meal.items.map { item ->
            FoodItemEntity(
                id = item.id,
                mealEntryId = meal.id,
                name = item.name,
                grams = item.grams,
                calories = item.calories,
                proteinGrams = item.proteinGrams,
                carbsGrams = item.carbsGrams,
                fatGrams = item.fatGrams,
                fiberGrams = item.fiberGrams,
                sugarGrams = item.sugarGrams,
                category = item.category.name,
                source = item.source.name,
            )
        }
        return mealDao.saveMealWithItems(mealEntity, itemEntities)
    }

    override suspend fun deleteMeal(mealId: Long) {
        mealDao.deleteMealById(mealId)
    }
}

private fun MealWithItems.toDomain(): MealEntry = MealEntry(
    id = meal.id,
    title = meal.title,
    mealType = meal.mealType?.let { runCatching { MealType.valueOf(it) }.getOrNull() },
    timestampMillis = meal.timestampMillis,
    rawText = meal.rawText,
    items = items.map { item ->
        FoodItem(
            id = item.id,
            name = item.name,
            grams = item.grams,
            calories = item.calories,
            proteinGrams = item.proteinGrams,
            carbsGrams = item.carbsGrams,
            fatGrams = item.fatGrams,
            fiberGrams = item.fiberGrams,
            sugarGrams = item.sugarGrams,
            category = runCatching { FoodCategory.valueOf(item.category) }.getOrDefault(FoodCategory.OTHER),
            source = runCatching { NutritionSource.valueOf(item.source) }.getOrDefault(NutritionSource.MANUAL),
        )
    },
)