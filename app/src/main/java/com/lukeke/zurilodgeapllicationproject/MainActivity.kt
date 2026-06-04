package com.lukeke.zurilodgeapllicationproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.lukeke.zurilodgeapllicationproject.ui.Screens.About
import com.lukeke.zurilodgeapllicationproject.ui.Screens.BookingScreen
import com.lukeke.zurilodgeapllicationproject.ui.Screens.HomeScreen
import com.lukeke.zurilodgeapllicationproject.ui.Screens.ViewRoomsScreen
import com.lukeke.zurilodgeapllicationproject.ui.theme.ZuriLodgeApllicationProjectTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           val navController = rememberNavController()
           ZuriLodgeApllicationProjectTheme {
            HomeScreen(navController)


          //  val navController = rememberNavController()
           // ZuriLodgeApllicationProjectTheme {
             //   ViewRoomsScreen(navController)

           //     val navController = rememberNavController()
            //    ZuriLodgeApllicationProjectTheme {
            //        BookingScreen(navController)

              // val navController = rememberNavController()
               // ZuriLodgeApllicationProjectTheme {
                //    About(navController)






                }


            }
        }
    }












