package com.lukeke.zurilodgeapllicationproject.ui.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.lukeke.zurilodgeapllicationproject.navigation.ABOUT_URL
import com.lukeke.zurilodgeapllicationproject.navigation.BOOK_URL
import com.lukeke.zurilodgeapllicationproject.navigation.ROOMS_URL
import com.lukeke.zurilodgeapllicationproject.navigation.SAFARI_URL

@Composable
fun HomeScreen(navHostController: NavHostController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F0E6))
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        // my  tittle

        Text(
            text = "Welcome to Zuri Lodge",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2E8B57)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // SUBTITLE

        Text(
            text = "Nestled in the heart of Amboseli, Zuri Lodge offers a perfect blend of comfort, nature, and authentic African hospitality. Surrounded by breathtaking landscapes and stunning views of Mount Kilimanjaro, the lodge provides guests with a peaceful escape where they can relax, explore wildlife, and experience unforgettable luxury stays. Whether visiting for adventure or relaxation, Zuri Lodge creates a warm and memorable experience for every traveler",
            fontSize = 18.sp,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(40.dp))

        //  book button

        Button(
            onClick = {
                navHostController.navigate(BOOK_URL)
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2E8B57)
            ),

            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)

        ) {

            Text(
                text = "Book a Stay",
                fontSize = 18.sp
            )

        }

        Spacer(modifier = Modifier.height(20.dp))

        //  rooms button

        Button(
            onClick = {
                navHostController.navigate(ROOMS_URL)
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White
            ),

            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)

        ) {

            Text(
                text = "View Rooms",
                fontSize = 18.sp,
                color = Color(0xFF2E8B57)
            )

        }

        Spacer(modifier = Modifier.height(20.dp))

        // visitors expirience button

        Button(
            onClick = {
                navHostController.navigate(SAFARI_URL)

            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White
            ),

            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)

        ) {

            Text(
                text = "Safari Experiences",
                fontSize = 18.sp,
                color = Color(0xFF2E8B57)
            )

        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Luxury accommodation, unforgettable safaris and authentic African hospitality.",
            fontSize = 16.sp,
            color = Color.Gray
        )
// about button
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = {
                navHostController.navigate(ABOUT_URL)

            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White
            ),

            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)

        ) {

            Text(
                text = "About Us",
                fontSize = 18.sp,
                color = Color(0xFF2E8B57)
            )

        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Luxury accommodation, unforgettable safaris and authentic African hospitality.",
            fontSize = 16.sp,
            color = Color.Gray
        )

    }

}

