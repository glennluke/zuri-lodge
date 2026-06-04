package com.lukeke.zurilodgeapllicationproject.ui.Screens



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.lukeke.zurilodgeapllicationproject.navigation.HOME_URL


@Composable
fun About (navHostController: NavHostController)

{
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
            .background(Color(0xFFF5F0E6)),




    ) {

        Text(
            text = "About Zuri Lodge",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF2E8B57)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Zuri Lodge is a peaceful and luxurious destination dedicated to providing guests with comfort, relaxation, and unforgettable experiences. We combine modern hospitality with warm African charm to create a welcoming environment for every visitor."
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Our Mission",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "To provide exceptional accommodation, outstanding customer service, and memorable experiences for every guest."
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Services Offered",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = """
                • Luxury Rooms
                
                • Restaurant & Dining
                
                • Swimming Pool
                
                • Free Wi-Fi
                
                • Airport Transfers
                
                • Conference Facilities
                
                • 24/7 Customer Support
            """.trimIndent()
        )

        Spacer(modifier = Modifier.height(30.dp))
        // back button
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