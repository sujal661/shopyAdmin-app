package com.example.shoppyadmin.screens

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.shoppyadmin.converters.StringUP
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun CategoryScreen(navController: NavController) {


    var context = LocalContext.current

    val supabase = createSupabaseClient(
        supabaseUrl = "https://zjlqdgfvfueubkbaxgyb.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InpqbHFkZ2Z2ZnVldWJrYmF4Z3liIiwicm9sZSI6ImFub24iLCJpYXQiOjE3MzMwNTI1OTcsImV4cCI6MjA0ODYyODU5N30.dVkkNt3Gd1-PHAcf8zXDracrAMWamLw5DphWaC40O6Q"
    ) {
        install(Auth)
        install(Postgrest)
        install(io.github.jan.supabase.storage.Storage)
        //install other modules
    }

    var catState by remember {
        mutableStateOf("")
    }

    var TitlecaseState by remember {
        mutableStateOf("")
    }









    TitlecaseState = StringUP(catState)







    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(50.dp))

        Card(modifier = Modifier.widthIn(min = 200.dp)) {

            Column(modifier = Modifier.padding(8.dp)) {
                Text(TitlecaseState)
            }
        }
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(value = catState, onValueChange = { catState = it })




        Button(
            onClick = {
                GlobalScope.launch(Dispatchers.IO) {

                    var job = launch {
                        var result = supabase.postgrest.from("categoryList").insert(
                            categoryOptions(category = TitlecaseState)
                        )
                    }

                    job.join()

                    withContext(Dispatchers.Main) {
                        Toast.makeText(context, "Category made successfully!", Toast.LENGTH_LONG)
                            .show()

                    }

                }


            }) {
            Text("send")
        }


    }
}