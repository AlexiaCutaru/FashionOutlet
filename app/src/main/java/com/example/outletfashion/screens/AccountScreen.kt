
package com.example.outletfashion.ui.screens

import androidx.compose.foundation.background
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.outletfashion.data.local.LoyaltyEntity
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.outletfashion.ui.theme.*

@Composable
fun AccountScreen(
    account: LoyaltyEntity,
    favoriteCount: Int,
    onFavoritesClick: () -> Unit,
    onClubClick: () -> Unit,
    onMatchClick: () -> Unit,
    onVisionClick: () -> Unit,
    onOutfitsClick: () -> Unit,
    onShakeClick: () -> Unit,
    onLogout: () -> Unit,
    busy: Boolean
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf(FirebaseAuth.getInstance().currentUser?.email.orEmpty()) }
    var phone by remember { mutableStateOf("") }

    var editingProfile by remember { mutableStateOf(false) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LuxuryWhite)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 26.dp)
    ) {
        Text(
            text = "MY ACCOUNT",
            fontSize = 29.sp,
            fontWeight = FontWeight.Light,
            letterSpacing = 2.sp,
            color = LuxuryBlack
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Your personal fashion space.",
            fontSize = 13.sp,
            color = LuxuryGray
        )

        Spacer(Modifier.height(30.dp))

        HorizontalDivider(color = LuxuryBorder)

        Spacer(Modifier.height(25.dp))

        Text(
            text = if (fullName.isBlank()) {
                "WELCOME TO OUTLET GALAXY"
            } else {
                "HELLO, ${fullName.uppercase()}"
            },
            fontSize = 17.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 1.sp,
            color = LuxuryBlack
        )

        Spacer(Modifier.height(10.dp))

        Text(
            text = "Manage your profile and shopping preferences.",
            fontSize = 12.sp,
            color = LuxuryGray
        )

        Spacer(Modifier.height(32.dp))

        Column(
            Modifier.fillMaxWidth().background(LuxuryBlack)
                .clickable(onClick = onClubClick).padding(22.dp)
        ) {
            Text("GALAXY CLUB", color = LuxuryWhite, fontSize = 11.sp, letterSpacing = 2.sp)
            Spacer(Modifier.height(12.dp))
            Text(account.level, color = LuxuryWhite, fontSize = 26.sp, fontWeight = FontWeight.Light)
            Spacer(Modifier.height(8.dp))
            Text("${account.availablePoints} PTS   →", color = LuxuryWhite, fontSize = 18.sp)
        }
        Spacer(Modifier.height(28.dp))
        Text("01 / YOUR PERSONAL STYLE", color = LuxuryGray, fontSize = 11.sp, letterSpacing = 1.sp)
        AccountMenuItem("GALAXY MATCH", "Discover your personal style", onMatchClick, Icons.Outlined.AutoAwesome)
        AccountMenuItem("GALAXY VISION", "Style with a photo", onVisionClick, Icons.Outlined.CameraAlt)
        AccountMenuItem("MY OUTFITS", "Create and manage your looks", onOutfitsClick, Icons.Outlined.Checkroom)
        AccountMenuItem("SHAKE TO DISCOVER", "Let fashion surprise you", onShakeClick, Icons.Outlined.PhoneAndroid)
        Spacer(Modifier.height(24.dp))
        Text("02 / YOUR ACCOUNT", color = LuxuryGray, fontSize = 11.sp, letterSpacing = 1.sp)
        AccountMenuItem("PERSONAL DETAILS", "Session-only profile preview", { editingProfile = true }, Icons.Outlined.Person)
        AccountMenuItem("MY FAVORITES", "$favoriteCount saved items", onFavoritesClick, Icons.Outlined.FavoriteBorder)
        Spacer(Modifier.height(20.dp))
        OutlinedButton(onClick = onLogout, enabled = !busy, modifier = Modifier.fillMaxWidth()) {
            Text("LOG OUT")
        }

        Spacer(Modifier.height(38.dp))

        HorizontalDivider(color = LuxuryBorder)

        Spacer(Modifier.height(20.dp))

        Text(
            text = "OUTLET GALAXY",
            fontSize = 13.sp,
            letterSpacing = 2.sp,
            color = LuxuryBlack
        )

        Spacer(Modifier.height(7.dp))

        Text(
            text = "Fashion. Discoveries. You.",
            fontSize = 11.sp,
            color = LuxuryGray
        )
    }

    if (editingProfile) {
        AlertDialog(
            onDismissRequest = { editingProfile = false },
            title = {
                Text("PERSONAL DETAILS")
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = fullName,
                        onValueChange = { fullName = it },
                        label = { Text("Full name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email address") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("Phone number") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = { editingProfile = false }
                ) {
                    Text("SAVE", color = LuxuryBlack)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { editingProfile = false }
                ) {
                    Text("CLOSE", color = LuxuryGray)
                }
            }
        )
    }

}

@Composable
private fun AccountMenuItem(
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    icon: ImageVector
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 19.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = LuxuryBlack, modifier = Modifier.size(24.dp))
            Spacer(Modifier.width(16.dp))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 1.sp,
                    color = LuxuryBlack
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = subtitle,
                    fontSize = 11.sp,
                    color = LuxuryGray
                )
            }

            Text(
                text = "›",
                fontSize = 25.sp,
                color = LuxuryGray
            )
        }
    }

    HorizontalDivider(color = LuxuryBorder)
}
