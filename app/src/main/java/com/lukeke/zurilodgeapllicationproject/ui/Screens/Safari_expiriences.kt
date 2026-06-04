package com.lukeke.zurilodgeapllicationproject.ui.Screens



import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import com.lukeke.zurilodgeapllicationproject.R
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.lukeke.zurilodgeapllicationproject.navigation.HOME_URL



@Composable
fun SafariExperienceScreen(navHostController: NavHostController) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F1E8))
            .padding(16.dp)
    ) {

        item {

            Text(
                text = "Safari Experiences",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4E342E)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Enjoy unforgettable wildlife adventures and luxury stays at Zuri Lodge.",
                fontSize = 16.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(20.dp))

           Image(painter = painterResource(id = R.drawable.safari_image),
              contentDescription = "Safari Image",
              modifier = Modifier
                 .fillMaxWidth(),
              contentScale = ContentScale.Crop
           )

            Spacer(modifier = Modifier.height(25.dp))
        }

        item {
            SimpleReview(
                image = R.drawable.person_one,
                name = "Glenn Luke",
                review = "Amazing safari views and friendly staff!"
            )
        }

        item {
            SimpleReview(
                image = R.drawable.person_two,
                name = "Nevile Mbariah",
                review = "The game drives were unforgettable."
            )
        }

        item {
            SimpleReview(
                image = R.drawable.person_three,
                name = "Zawadi Sire",
                review = "Beautiful lodge and relaxing atmosphere."
            )
        }
    }
}

@Composable
fun SimpleReview(
    image: Int,
    name: String,
    review: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        Image(
            painter = painterResource(id = image),
            contentDescription = "Guest",

            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape),

            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(14.dp))

        Column {

            Text(
                text = name,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Row {

                repeat(5) {

                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Star",
                        tint = Color(0xFFFFC107)
                    )
                }
            }

            Text(
                text = review,
                fontSize = 15.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(10.dp))
            //Back btn
        }
    }
}