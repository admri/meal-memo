package app.mealmemo.data.repository

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import app.mealmemo.data.local.MealMemoDatabase
import app.mealmemo.domain.model.FoodCategory
import app.mealmemo.domain.model.FoodItem
import app.mealmemo.domain.model.MealEntry
import app.mealmemo.domain.model.MealType
import app.mealmemo.domain.model.NutritionSource
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RoomMealRepositoryTest {
    private lateinit var db: MealMemoDatabase
    private lateinit var repository: RoomMealRepository

    @Before
    fun setup() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            MealMemoDatabase::class.java,
        ).allowMainThreadQueries().build()
        repository = RoomMealRepository(db.mealDao())
    }

    @After
    fun teardown() {
        db.close()
    }

    @Test
    fun saveEditAndDeleteMeal() = runBlocking {
        // 1. Insert a new meal with 1 item
        val initialMeal = MealEntry(
            title = "Toast",
            mealType = MealType.BREAKFAST,
            timestampMillis = 1_000L,
            items = listOf(
                FoodItem(
                    name = "Bread",
                    grams = 60.0,
                    calories = 160,
                    proteinGrams = 5.0,
                    carbsGrams = 30.0,
                    fatGrams = 2.0,
                    category = FoodCategory.GRAIN,
                    source = NutritionSource.MANUAL,
                )
            ),
        )
        val savedId = repository.saveMeal(initialMeal)

        // 2. Verify it reads back with its item
        val loaded = repository.getMealById(savedId)!!
        assertEquals("Toast", loaded.title)
        assertEquals(1, loaded.items.size)
        assertEquals(160, loaded.totalCalories)

        // 3. Edit the meal and add an item
        repository.saveMeal(
            loaded.copy(
                title = "Toast with butter",
                items = loaded.items + FoodItem(
                    name = "Butter",
                    grams = 10.0,
                    calories = 72,
                    proteinGrams = 0.1,
                    carbsGrams = 0.0,
                    fatGrams = 8.0,
                    category = FoodCategory.DAIRY,
                ),
            )
        )
        val updated = repository.getMealById(savedId)!!
        assertEquals("Toast with butter", updated.title)
        assertEquals(2, updated.items.size)
        assertEquals(232, updated.totalCalories)

        // 4. Delete and verify it's gone
        repository.deleteMeal(savedId)
        assertEquals(0, repository.observeAllMeals().first().size)
    }
}