package com.example.outletfashion.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.outletfashion.data.local.LoyaltyEntity
import com.example.outletfashion.ui.theme.*

@Composable
fun GalaxyClubScreen(
    account: LoyaltyEntity,
    onRedeem: (Int, Int, Int) -> Unit,
    onBack: () -> Unit
) {
    val nextLevel = when {
        account.totalEarnedPoints < 500 -> "NAVIGATOR"
        account.totalEarnedPoints < 1500 -> "LEGEND"
        else -> "LEGEND"
    }

    val nextTarget = when {
        account.totalEarnedPoints < 500 -> 500
        else -> 1500
    }

    val progress = (
            account.totalEarnedPoints.toFloat() / nextTarget
            ).coerceIn(0f, 1f)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LuxuryWhite)
    ) {
        TextButton(onClick = onBack) {
            Text("← BACK", color = LuxuryBlack)
        }

        HorizontalDivider(color = LuxuryBorder)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(22.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                Text(
                    "GALAXY CLUB",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Light,
                    letterSpacing = 2.sp,
                    color = LuxuryBlack
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    "Your style. Your rewards. Your galaxy.",
                    fontSize = 13.sp,
                    color = LuxuryGray
                )
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(LuxuryBlack)
                        .padding(24.dp)
                ) {
                    Text(
                        "YOUR MEMBERSHIP",
                        color = LuxuryWhite,
                        fontSize = 11.sp,
                        letterSpacing = 2.sp
                    )

                    Spacer(Modifier.height(16.dp))

                    Text(
                        account.level,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Light,
                        color = LuxuryWhite,
                        letterSpacing = 2.sp
                    )

                    Spacer(Modifier.height(24.dp))

                    Text(
                        "${account.availablePoints} PTS",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Light,
                        color = LuxuryWhite
                    )

                    Text(
                        "Available points",
                        fontSize = 12.sp,
                        color = LuxuryWhite
                    )

                    Spacer(Modifier.height(22.dp))

                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth(),
                        color = LuxuryWhite,
                        trackColor = LuxuryGray
                    )

                    Spacer(Modifier.height(10.dp))

                    Text(
                        text = if (account.level == "LEGEND") {
                            "Highest membership level unlocked"
                        } else {
                            "${nextTarget - account.totalEarnedPoints} points to $nextLevel"
                        },
                        fontSize = 12.sp,
                        color = LuxuryWhite
                    )

                    Spacer(Modifier.height(12.dp))

                    Text(
                        "Lifetime points: ${account.totalEarnedPoints}",
                        fontSize = 11.sp,
                        color = LuxuryWhite
                    )
                }
            }

            item {
                ClubHeading("01 / HOW IT WORKS")

                Text(
                    "Earn 1 point for every LEU spent on products in a confirmed demo order.",
                    fontSize = 13.sp,
                    color = LuxuryGray
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    "Redeem points for exclusive discounts and unlock new membership levels.",
                    fontSize = 13.sp,
                    color = LuxuryGray
                )
            }

            item {
                ClubHeading("02 / YOUR ACTIVE REWARD")

                Text(
                    if (account.pendingDiscount > 0) {
                        "${account.pendingDiscount}% OFF your next order"
                    } else {
                        "No active reward"
                    },
                    fontSize = 16.sp,
                    color = LuxuryBlack
                )
            }

            item {
                ClubHeading("03 / EXCLUSIVE REWARDS")

                ClubReward(
                    title = "5% OFF",
                    cost = 100,
                    minimumTotal = 0,
                    requiredLevel = "EXPLORER",
                    account = account,
                    onClick = { onRedeem(100, 5, 0) }
                )

                ClubReward(
                    title = "10% OFF",
                    cost = 250,
                    minimumTotal = 0,
                    requiredLevel = "EXPLORER",
                    account = account,
                    onClick = { onRedeem(250, 10, 0) }
                )

                ClubReward(
                    title = "15% OFF",
                    cost = 500,
                    minimumTotal = 500,
                    requiredLevel = "NAVIGATOR",
                    account = account,
                    onClick = { onRedeem(500, 15, 500) }
                )

                ClubReward(
                    title = "25% OFF",
                    cost = 1000,
                    minimumTotal = 1500,
                    requiredLevel = "LEGEND",
                    account = account,
                    onClick = { onRedeem(1000, 25, 1500) }
                )
            }

            item {
                ClubHeading("04 / MEMBERSHIP LEVELS")

                ClubLevel(
                    "EXPLORER",
                    "0 – 499 points",
                    "Access to essential rewards.",
                    account.level == "EXPLORER"
                )

                ClubLevel(
                    "NAVIGATOR",
                    "500 – 1499 points",
                    "Unlock enhanced discounts.",
                    account.level == "NAVIGATOR"
                )

                ClubLevel(
                    "LEGEND",
                    "1500+ points",
                    "Access to exclusive premium rewards.",
                    account.level == "LEGEND"
                )
            }

            item {
                Text(
                    "Academic demonstration. No real purchases or payments.",
                    fontSize = 11.sp,
                    color = LuxuryGray
                )
            }
        }
    }
}

@Composable
private fun ClubHeading(title: String) {
    Text(
        text = title,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        letterSpacing = 1.5.sp,
        color = LuxuryBlack,
        modifier = Modifier.padding(bottom = 14.dp)
    )
}

@Composable
private fun ClubReward(
    title: String,
    cost: Int,
    minimumTotal: Int,
    requiredLevel: String,
    account: LoyaltyEntity,
    onClick: () -> Unit
) {
    val unlocked =
        account.totalEarnedPoints >= minimumTotal

    val canRedeem =
        unlocked &&
                account.availablePoints >= cost &&
                account.pendingDiscount == 0

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    ) {
        Text(
            title,
            fontSize = 24.sp,
            fontWeight = FontWeight.Light,
            color = LuxuryBlack
        )

        Spacer(Modifier.height(6.dp))

        Text(
            "$cost PTS · $requiredLevel",
            fontSize = 12.sp,
            color = LuxuryGray
        )

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = onClick,
            enabled = canRedeem,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(0.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = LuxuryBlack,
                contentColor = LuxuryWhite
            )
        ) {
            Text(
                when {
                    !unlocked -> "LEVEL LOCKED"
                    account.pendingDiscount > 0 ->
                        "REWARD ALREADY ACTIVE"
                    account.availablePoints < cost ->
                        "NOT ENOUGH POINTS"
                    else -> "REDEEM REWARD"
                },
                fontSize = 11.sp,
                letterSpacing = 1.sp
            )
        }

        Spacer(Modifier.height(16.dp))

        HorizontalDivider(color = LuxuryBorder)
    }
}

@Composable
private fun ClubLevel(
    title: String,
    range: String,
    description: String,
    active: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                if (active) LuxuryBlack else LuxuryWhite
            )
            .padding(18.dp)
    ) {
        val textColor =
            if (active) LuxuryWhite else LuxuryBlack

        Text(
            title,
            fontSize = 20.sp,
            letterSpacing = 2.sp,
            fontWeight = FontWeight.Light,
            color = textColor
        )

        Spacer(Modifier.height(6.dp))

        Text(
            range,
            fontSize = 12.sp,
            color = textColor
        )

        Spacer(Modifier.height(6.dp))

        Text(
            description,
            fontSize = 12.sp,
            color = textColor
        )

        if (active) {
            Spacer(Modifier.height(10.dp))

            Text(
                "CURRENT LEVEL",
                fontSize = 10.sp,
                letterSpacing = 1.5.sp,
                color = LuxuryWhite
            )
        }
    }

    Spacer(Modifier.height(8.dp))
}