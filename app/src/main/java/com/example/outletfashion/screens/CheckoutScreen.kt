package com.example.outletfashion.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.outletfashion.data.model.CartItem
import com.example.outletfashion.ui.theme.*
import kotlin.math.roundToInt

@Composable
fun CheckoutScreen(
    cartItems: List<CartItem>,
    discountPercent: Int,
    busy: Boolean,
    ready: Boolean,
    onConfirm: (Int) -> Unit,
    onBack: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var postalCode by remember { mutableStateOf("") }
    var deliveryMethod by remember { mutableStateOf("Curier") }
    var orderPreview by remember { mutableStateOf(false) }

    val subtotal = cartItems.sumOf {
        it.product.price * it.quantity
    }

    val discountAmount =
        (subtotal * discountPercent).roundToInt() / 100.0

    val discountedSubtotal =
        (subtotal - discountAmount).coerceAtLeast(0.0)

    val shipping =
        if (deliveryMethod == "Curier") 19.90 else 0.0

    val total = discountedSubtotal + shipping

    val earnedPoints =
        discountedSubtotal.toInt()

    val formValid = fullName.isNotBlank() &&
            phone.isNotBlank() &&
            email.isNotBlank() &&
            city.isNotBlank() &&
            address.isNotBlank() &&
            postalCode.isNotBlank() &&
            cartItems.isNotEmpty()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LuxuryWhite)
    ) {
        TextButton(
            onClick = onBack,
            enabled = !busy
        ) {
            Text("← BACK TO BAG", color = LuxuryBlack)
        }

        HorizontalDivider(color = LuxuryBorder)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                "CHECKOUT",
                fontSize = 27.sp,
                fontWeight = FontWeight.Light,
                letterSpacing = 2.sp,
                color = LuxuryBlack
            )

            Spacer(Modifier.height(8.dp))

            Text(
                "Complete your delivery details",
                fontSize = 13.sp,
                color = LuxuryGray
            )

            Spacer(Modifier.height(28.dp))

            CheckoutHeading("CONTACT INFORMATION")

            CheckoutField(
                value = fullName,
                onValueChange = { fullName = it },
                label = "Full name"
            )

            CheckoutField(
                value = email,
                onValueChange = { email = it },
                label = "Email address"
            )

            CheckoutField(
                value = phone,
                onValueChange = { phone = it },
                label = "Phone number"
            )

            Spacer(Modifier.height(24.dp))

            CheckoutHeading("DELIVERY ADDRESS")

            CheckoutField(
                value = city,
                onValueChange = { city = it },
                label = "City"
            )

            CheckoutField(
                value = address,
                onValueChange = { address = it },
                label = "Street and number"
            )

            CheckoutField(
                value = postalCode,
                onValueChange = { postalCode = it },
                label = "Postal code"
            )

            Spacer(Modifier.height(24.dp))

            CheckoutHeading("DELIVERY METHOD")

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = deliveryMethod == "Curier",
                    onClick = { deliveryMethod = "Curier" }
                )

                Text(
                    "Courier delivery",
                    fontSize = 13.sp,
                    color = LuxuryBlack
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = deliveryMethod == "Ridicare",
                    onClick = { deliveryMethod = "Ridicare" }
                )

                Text(
                    "Store pickup (demo)",
                    fontSize = 13.sp,
                    color = LuxuryBlack
                )
            }

            Spacer(Modifier.height(24.dp))

            CheckoutHeading("ORDER SUMMARY")

            cartItems.forEach { item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 7.dp),
                    horizontalArrangement =
                        Arrangement.SpaceBetween
                ) {
                    Text(
                        "${item.product.name} (${item.size}) x${item.quantity}",
                        modifier = Modifier.weight(1f),
                        fontSize = 12.sp,
                        color = LuxuryGray
                    )

                    Text(
                        "%.2f LEI".format(
                            item.product.price * item.quantity
                        ),
                        fontSize = 12.sp,
                        color = LuxuryBlack
                    )
                }
            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                color = LuxuryBorder
            )

            SummaryRow("Subtotal", subtotal)

            if (discountPercent > 0) {
                SummaryRow(
                    "Galaxy Club ($discountPercent% OFF)",
                    -discountAmount
                )
            }

            SummaryRow("Shipping (demo)", shipping)

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {
                Text(
                    "TOTAL",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = LuxuryBlack
                )

                Text(
                    "%.2f LEI".format(total),
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = LuxuryBlack
                )
            }

            Spacer(Modifier.height(24.dp))

            // GALAXY CLUB REWARDS

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(LuxuryBlack)
                    .padding(20.dp)
            ) {
                Text(
                    "GALAXY CLUB",
                    fontSize = 12.sp,
                    letterSpacing = 2.sp,
                    color = LuxuryWhite
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    "+$earnedPoints PTS",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Light,
                    color = LuxuryWhite
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    "Points you will earn with this order.",
                    fontSize = 12.sp,
                    color = LuxuryWhite
                )

                if (discountPercent > 0) {
                    Spacer(Modifier.height(12.dp))

                    Text(
                        "Your $discountPercent% reward has been applied.",
                        fontSize = 12.sp,
                        color = LuxuryWhite
                    )
                }
            }

            Spacer(Modifier.height(25.dp))

            Button(
                onClick = { orderPreview = true },
                enabled = formValid && !busy && ready,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(0.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = LuxuryBlack,
                    contentColor = LuxuryWhite
                )
            ) {
                Text(
                    "PREVIEW ORDER",
                    letterSpacing = 1.5.sp
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(
                "Academic demo only. No real order or payment will be processed.",
                fontSize = 11.sp,
                color = LuxuryGray
            )
        }
    }

    if (orderPreview) {
        AlertDialog(
            onDismissRequest = {
                if (!busy) {
                    orderPreview = false
                }
            },
            title = {
                Text("Order preview")
            },
            text = {
                Text(
                    "Name: $fullName\n" +
                            "City: $city\n" +
                            "Delivery: $deliveryMethod\n" +
                            "Total: %.2f LEI\n".format(total) +
                            "Galaxy Club: +$earnedPoints PTS\n\n" +
                            "Confirm this demo order to earn your loyalty points. No real payment will be processed."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onConfirm(earnedPoints)
                    },
                    enabled = !busy && formValid && ready
                ) {
                    Text(
                        if (busy) "SAVING..."
                        else "CONFIRM DEMO ORDER",
                        color = LuxuryBlack
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        orderPreview = false
                    },
                    enabled = !busy
                ) {
                    Text("CANCEL", color = LuxuryGray)
                }
            }
        )
    }
}

@Composable
private fun CheckoutHeading(title: String) {
    Text(
        text = title,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        letterSpacing = 1.4.sp,
        color = LuxuryBlack,
        modifier = Modifier.padding(bottom = 12.dp)
    )
}

@Composable
private fun CheckoutField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = LuxuryBlack,
            unfocusedBorderColor = LuxuryBorder
        )
    )
}

@Composable
private fun SummaryRow(
    label: String,
    amount: Double
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {
        Text(
            label,
            fontSize = 12.sp,
            color = LuxuryGray
        )

        Text(
            "%.2f LEI".format(amount),
            fontSize = 12.sp,
            color = LuxuryBlack
        )
    }
}