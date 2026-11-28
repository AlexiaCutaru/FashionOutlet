package com.example.outletfashion.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface OutfitDao {
    @Insert
    suspend fun insertOutfit(outfit: OutfitEntity)

    @Query("SELECT * FROM outfits WHERE userId = :userId ORDER BY id DESC")
    fun getAllOutfits(userId: String): Flow<List<OutfitEntity>>

    @Query("UPDATE outfits SET name = :name, style = :style, budget = :budget WHERE id = :id AND userId = :userId")
    suspend fun updateOutfit(id: Int, userId: String, name: String, style: String, budget: Double): Int

    @Query("DELETE FROM outfits WHERE id = :id AND userId = :userId")
    suspend fun deleteOutfit(id: Int, userId: String): Int

    @Query("SELECT COUNT(*) FROM outfits WHERE userId = ''")
    fun observeLegacyCount(): Flow<Int>

    @Query("UPDATE outfits SET userId = :userId WHERE userId = '' AND :userId != ''")
    suspend fun importLegacyOutfits(userId: String): Int
}
