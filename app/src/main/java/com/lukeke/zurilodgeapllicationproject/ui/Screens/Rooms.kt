package com.lukeke.zurilodgeapllicationproject.ui.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.lukeke.zurilodgeapllicationproject.R
import com.lukeke.zurilodgeapllicationproject.navigation.HOME_URL


@Composable
fun ViewRoomsScreen(navHostController: NavHostController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Title
        Text(
            text = "Available Rooms",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))




            Column {

                // Room Image
                Image(
                    painter = painterResource(id = R.drawable.room_image),
                    contentDescription = "Deluxe Room",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                    contentScale = ContentScale.Crop
                )



                Spacer(modifier = Modifier.height(12.dp))

                Column(modifier = Modifier.padding(12.dp)) {

                    // Room Name
                    Text(
                        text = "Deluxe Room",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // Description
                    Text(
                        text = "A spacious deluxe room with a king-size bed, free Wi-Fi, air conditioning, and a beautiful view of Amboseli.",
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Price
                    Text(
                        text = "Ksh 8,500 per night",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )



                    Spacer(modifier = Modifier.height(16.dp))
                    Spacer(modifier = Modifier.height(16.dp))



                        Column {

                            // Room Image 2
                            Image(
                                painter = painterResource(id = R.drawable.room_image2),
                                contentDescription = "Honeymoon Suite",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(150.dp)
                                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                                contentScale = ContentScale.Crop
                            )



                            Spacer(modifier = Modifier.height(12.dp))

                            Column(modifier = Modifier.padding(12.dp)) {

                                // Room Name
                                Text(
                                    text = "Honeymoon Suite",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                // Description
                                Text(
                                    text = " The modern honeymoon lodge room offers an elevated, romantic getaway featuring upscale privacy, stunning landscapes, and personalized touches",
                                    fontSize = 14.sp
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                // Price
                                Text(
                                    text = "Ksh 10,000 per night",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                //back btn
                                Spacer(modifier = Modifier.height(16.dp))
                                Button(
                                    onClick = {
                                        navHostController.navigate(HOME_URL)
                                    } ,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Return Home")
                                }


                            }
                        }
                    }
                }
            }
        }

