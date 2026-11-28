package com.example.outletfashion.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [OutfitEntity::class],
    version = 2,
    exportSchema = false
)
abstract class OutfitDatabase : RoomDatabase() {

    abstract fun outfitDao(): OutfitDao

    companion object {
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE outfits ADD COLUMN userId TEXT NOT NULL DEFAULT ''")
            }
        }


        @Volatile
        private var INSTANCE: OutfitDatabase? = null

        fun getDatabase(context: Context): OutfitDatabase {
            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    OutfitDatabase::class.java,
                    "outlet_galaxy_database"
                ).addMigrations(MIGRATION_1_2).build()

                INSTANCE = instance
                instance
            }
        }
    }
}