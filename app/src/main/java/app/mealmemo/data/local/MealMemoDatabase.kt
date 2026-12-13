package app.mealmemo.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import app.mealmemo.data.local.dao.MealDao
import app.mealmemo.data.local.entity.FoodItemEntity
import app.mealmemo.data.local.entity.MealEntryEntity

@Database(
    entities = [MealEntryEntity::class, FoodItemEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class MealMemoDatabase : RoomDatabase() {
    abstract fun mealDao(): MealDao

    companion object {
        @Volatile
        private var INSTANCE: MealMemoDatabase? = null

        fun getInstance(context: Context): MealMemoDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    MealMemoDatabase::class.java,
                    "mealmemo.db",
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}