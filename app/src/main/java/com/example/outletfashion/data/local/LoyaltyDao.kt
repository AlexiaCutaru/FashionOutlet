package com.example.outletfashion.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
abstract class LoyaltyDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract suspend fun createAccount(
        account: LoyaltyEntity
    )

    @Query(
        "SELECT * FROM loyalty_accounts WHERE userId = :userId"
    )
    abstract fun observeAccount(
        userId: String
    ): Flow<LoyaltyEntity?>

    @Query(
        "SELECT * FROM loyalty_accounts WHERE userId = :userId"
    )
    abstract suspend fun getAccount(
        userId: String
    ): LoyaltyEntity?

    @Query("""
        UPDATE loyalty_accounts
        SET availablePoints = availablePoints + :points,
            totalEarnedPoints = totalEarnedPoints + :points,
            pendingDiscount = 0
        WHERE userId = :userId
    """)
    abstract suspend fun completePurchase(
        userId: String,
        points: Int
    )

    @Query("""
        UPDATE loyalty_accounts
        SET availablePoints = availablePoints - :cost,
            pendingDiscount = :discount
        WHERE userId = :userId
        AND availablePoints >= :cost
        AND totalEarnedPoints >= :minimumTotal
        AND pendingDiscount = 0
    """)
    abstract suspend fun redeemReward(
        userId: String,
        cost: Int,
        discount: Int,
        minimumTotal: Int
    ): Int

    @Transaction
    open suspend fun finishOrder(
        userId: String,
        points: Int
    ) {
        createAccount(LoyaltyEntity(userId))
        completePurchase(userId, points.coerceAtLeast(0))
    }
}