package com.example.shoppyadmin.screens

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.storage.Storage
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


@OptIn(DelicateCoroutinesApi::class)
@Composable
fun checkItems(navController: NavController,viewM: MainViewModel) {



    val context = LocalContext.current

    val supabase = createSupabaseClient(
        supabaseUrl = "https://zjlqdgfvfueubkbaxgyb.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InpqbHFkZ2Z2ZnVldWJrYmF4Z3liIiwicm9sZSI6ImFub24iLCJpYXQiOjE3MzMwNTI1OTcsImV4cCI6MjA0ODYyODU5N30.dVkkNt3Gd1-PHAcf8zXDracrAMWamLw5DphWaC40O6Q"
    ) {
        install(Auth)
        install(Postgrest)
        install(Storage)
        //install other modules
    }

    Column(modifier = Modifier.fillMaxSize(),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
        ) {

        var stateList = remember {
            mutableStateListOf<product>(

            )
        }

        var trueState by remember {
            mutableStateOf(false)
        }

        Text(stateList.size.toString())











            LazyColumn(modifier = Modifier.size(500.dp).background(Color.LightGray)) {

                items(stateList) {


                    it->




                        Card {
                        Text(it.name, fontSize = 20.sp)
                        Spacer(Modifier.height(8.dp))

                        Text(it.image, fontSize = 20.sp)
                        Spacer(Modifier.height(8.dp))

                        Text(it.company, fontSize = 20.sp)
                        Spacer(Modifier.height(8.dp))

                        Text(it.price.toString(), fontSize = 20.sp)
                        Spacer(Modifier.height(8.dp))

                            if (trueState){
                                AsyncImage(supabase.storage.from("Photos").publicUrl(it.image),null)
                            }




                        Spacer(Modifier.height(8.dp))
                    }


                    Text(stateList.size.toString(), fontSize = 20.sp)
                    Spacer(Modifier.height(20.dp))
                }

            }




        Button(
            onClick = {GlobalScope.launch(Dispatchers.IO) {


                var job = launch(Dispatchers.IO) {
                    var result = supabase.postgrest.from("ProductList").select().decodeList<product>()

                    if(result.isNotEmpty()){
                        Log.d("TAG","LIST is not empty")

                    }else{
                        Log.d("TAG","LIST is  empty")
                        //  Log.d("TAG","${result}")

                    }

                    stateList.addAll(result)

                    trueState = true

                }

                job.join()



                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "got data", Toast.LENGTH_LONG).show()

                }
            }}
        ) {
            Text("get data")
        }

    }

}
