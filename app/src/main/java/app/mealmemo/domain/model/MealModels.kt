package app.mealmemo.domain.model

enum class MealType {
    BREAKFAST,
    LUNCH,
    DINNER,
    SNACK,
}

enum class FoodCategory {
    VEGETABLE,
    FRUIT,
    MEAT,
    FISH,
    DAIRY,
    GRAIN,
    LEGUME,
    SWEET,
    FAST_FOOD,
    DRINK,
    OTHER,
}

enum class NutritionSource {
    USDA,
    OFF,
    ESTIMATE,
    MANUAL,
}

data class MealEntry(
    val id: Long = 0L,
    val title: String,
    val mealType: MealType? = null,
    val timestampMillis: Long,
    val rawText: String? = null,
    val items: List<FoodItem> = emptyList(),
) {
    val totalCalories: Int get() = items.sumOf { it.calories }
    val totalProtein: Double get() = items.sumOf { it.proteinGrams }
    val totalCarbs: Double get() = items.sumOf { it.carbsGrams }
    val totalFat: Double get() = items.sumOf { it.fatGrams }
    val totalFiber: Double get() = items.sumOf { it.fiberGrams }
    val totalSugar: Double get() = items.sumOf { it.sugarGrams }
}

data class FoodItem(
    val id: Long = 0L,
    val name: String,
    val grams: Double,
    val calories: Int,
    val proteinGrams: Double,
    val carbsGrams: Double,
    val fatGrams: Double,
    val fiberGrams: Double = 0.0,
    val sugarGrams: Double = 0.0,
    val category: FoodCategory = FoodCategory.OTHER,
    val source: NutritionSource = NutritionSource.MANUAL,
)