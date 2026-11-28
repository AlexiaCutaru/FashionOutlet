package com.example.outletfashion.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [LoyaltyEntity::class],
    version = 1,
    exportSchema = false
)
abstract class LoyaltyDatabase : RoomDatabase() {

    abstract fun loyaltyDao(): LoyaltyDao

    companion object {

        @Volatile
        private var INSTANCE: LoyaltyDatabase? = null

        fun getDatabase(
            context: Context
        ): LoyaltyDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    LoyaltyDatabase::class.java,
                    "galaxy_loyalty_database"
                ).build().also {
                    INSTANCE = it
                }
            }
        }
    }
}