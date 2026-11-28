package com.example.outletfashion.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "outfits")
data class OutfitEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,
    val style: String,
    val budget: Double,
    @ColumnInfo(defaultValue = "''")
    val userId: String
)