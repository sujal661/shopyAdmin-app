package com.example.shoppyadmin

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.shoppyadmin.screens.CategoryScreen
import com.example.shoppyadmin.screens.CustomDataScreen
import com.example.shoppyadmin.screens.HomeScreen
import com.example.shoppyadmin.screens.LobbyScreen
import com.example.shoppyadmin.screens.MainViewModel
import com.example.shoppyadmin.screens.MakeCategorySc
import com.example.shoppyadmin.screens.checkItems
//import com.example.shoppyadmin.screens.checkUtems
import com.example.shoppyadmin.screens.homesc
import com.example.shoppyadmin.screens.lobbyScreen
import com.example.shoppyadmin.ui.theme.ShoppyAdminTheme
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class MainActivity : ComponentActivity() {

    val viewmodel by viewModels<MainViewModel>()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShoppyAdminTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    Column(modifier = Modifier.padding(paddingValues = innerPadding)) {

                        var navController = rememberNavController()

                        NavHost(navController = navController, startDestination = lobbyScreen) {

                            composable<HomeScreen> {
                                homesc(navController = navController,viewmodel)
                            }

                            composable<CustomDataScreen>{
                              checkItems(navController,viewmodel)
                            }

                            composable<lobbyScreen>{
                             LobbyScreen(navController,viewmodel)
                            }

                            composable<MakeCategorySc>{
                             CategoryScreen(navController)
                            }
                        }


                    }
                }
            }
        }
    }
}

