package com.example.outletfashion.data.local

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey

@Entity(tableName = "loyalty_accounts")
data class LoyaltyEntity(
    @PrimaryKey
    val userId: String,
    val availablePoints: Int = 0,
    val totalEarnedPoints: Int = 0,
    val pendingDiscount: Int = 0
) {
    @get:Ignore
    val level: String
        get() = when {
            totalEarnedPoints >= 1500 -> "LEGEND"
            totalEarnedPoints >= 500 -> "NAVIGATOR"
            else -> "EXPLORER"
        }
}