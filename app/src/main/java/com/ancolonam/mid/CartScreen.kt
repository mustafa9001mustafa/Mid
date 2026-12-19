package com.ancolonam.mid


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ancolonam.mid.Item.CartItem
import com.ancolonam.mid.Item.CartItemRow

val cartItemsList = listOf(
    CartItem("Michelin Corn", "2x", "6Kg", "25.5 SR", R.drawable.one),
    CartItem("ice Corn", "3x", "3Kg", "19.5 SR", R.drawable.tow),
    CartItem("box Corn", "5x", "14Kg", "39.5 SR", R.drawable.three),
    CartItem("Michelin Corn", "2x", "6Kg", "25.5 SR", R.drawable.one),
    CartItem("ice Corn", "3x", "3Kg", "19.5 SR", R.drawable.tow),
    CartItem("box Corn", "2x", "14Kg", "35.5 SR", R.drawable.three),
    CartItem("non Corn", "3x", "2Kg", "15.5 SR", R.drawable.one),
    CartItem("one Corn", "2x", "10Kg", "18.5 SR", R.drawable.tow)
)

@Composable
fun CartScreen(navigation: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(id = R.color.back_ground_white))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(colorResource(id = R.color.app_color))
                .padding(top = 35.dp, bottom = 15.dp, start = 10.dp, end = 15.dp)
        ) {
            IconButton(
                onClick = {
                    navigation.navigate("welcome") {
                        popUpTo("welcome") { inclusive = true }
                    }
                },
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = colorResource(id = R.color.white)
                )
            }

            Text(
                text = "Cart",
                color = colorResource(id = R.color.white),
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.align(Alignment.Center)
            )

            Text(
                text = "8 items",
                color = colorResource(id = R.color.white),
                fontSize = 16.sp,
                modifier = Modifier.align(Alignment.CenterEnd)
            )
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 10.dp, vertical = 15.dp),
            shape = RoundedCornerShape(5.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorResource(id = R.color.white)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                itemsIndexed(cartItemsList) { index, item ->
                    CartItemRow(
                        item = item,
                        showDivider = index < cartItemsList.lastIndex
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp)
                .background(colorResource(id = R.color.app_color))
                .clickable { },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Check Out (199 SR)",
                color = colorResource(id = R.color.white),
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}