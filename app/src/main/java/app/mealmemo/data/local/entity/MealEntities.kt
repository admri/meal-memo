package app.mealmemo.data.local.entity

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.Relation

@Entity(tableName = "meal_entries")
data class MealEntryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val title: String,
    val mealType: String?,
    val timestampMillis: Long,
    val rawText: String?,
)

@Entity(
    tableName = "food_items",
    foreignKeys = [
        ForeignKey(
            entity = MealEntryEntity::class,
            parentColumns = ["id"],
            childColumns = ["mealEntryId"],
            onDelete = ForeignKey.CASCADE,
        )
    ],
    indices = [Index(value = ["mealEntryId"])],
)
data class FoodItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val mealEntryId: Long,
    val name: String,
    val grams: Double,
    val calories: Int,
    val proteinGrams: Double,
    val carbsGrams: Double,
    val fatGrams: Double,
    val fiberGrams: Double,
    val sugarGrams: Double,
    val category: String,
    val source: String,
)

data class MealWithItems(
    @Embedded val meal: MealEntryEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "mealEntryId",
    )
    val items: List<FoodItemEntity>,
)