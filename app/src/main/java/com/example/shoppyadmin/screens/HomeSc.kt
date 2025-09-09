package com.example.shoppyadmin.screens

import android.annotation.SuppressLint
import android.app.LauncherActivity
import android.net.Uri
import android.net.http.HttpResponseCache.install
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.shoppyadmin.R
import com.google.android.gms.auth.api.signin.internal.Storage
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.ktx.storage
import com.google.rpc.context.AttributeContext
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.status.SessionSource
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.storage.storage
import io.github.jan.supabase.storage.upload
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import okhttp3.internal.notify
import java.util.UUID

@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun homesc(navController: NavController,viewModel: MainViewModel) {


    val supabase = createSupabaseClient(
        supabaseUrl = "https://zjlqdgfvfueubkbaxgyb.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InpqbHFkZ2Z2ZnVldWJrYmF4Z3liIiwicm9sZSI6ImFub24iLCJpYXQiOjE3MzMwNTI1OTcsImV4cCI6MjA0ODYyODU5N30.dVkkNt3Gd1-PHAcf8zXDracrAMWamLw5DphWaC40O6Q"
    ) {
        install(Auth)
        install(Postgrest)
        install(io.github.jan.supabase.storage.Storage)
        //install other modules
    }




    var Strongedb = Firebase.storage.reference
    var context = LocalContext.current


    var nameState by remember {
        mutableStateOf("")
    }

    var CompanyState by remember {
        mutableStateOf("")
    }

    var PriceState by remember {
        mutableStateOf("")
    }

    var ImageState by remember {
        mutableStateOf(R.drawable.dummiimg)
    }

    var Selected_ImageState by remember {
        mutableStateOf<Uri?>(null)
    }


    var uploaded_Img_Uri by remember {
        mutableStateOf<Uri?>(null)
    }



    var image_Id_Show by remember {
        mutableStateOf<String?>(null)
    }


    var cat_Option_State_Chips by remember {
        mutableStateOf(-1)
    }

    var Selected_Cat_option_Value by remember {
        mutableStateOf("")
    }














    var list = mutableListOf<product>()

    var proListState = remember {
        mutableStateListOf<product>()
    }

   // Log.d("TAG","${proListState[0]}")


//    var obj  =  product(
//        image = 6,
//        name = "etgg",
//        company = "llpk",
//        price = 654
//    )

  //  list[0] = product(image = Selected_ImageState.toString(), name = nameState, company = CompanyState, price = PriceState.toInt() )

  //  var pro = product(image = 5, name = nameState, company = CompanyState, price = PriceState.toInt())


//    if(nameState.isNotBlank() && CompanyState.isNotBlank() && PriceState.isNotBlank() && Selected_ImageState != null){
//      proListState[0] = pro
//    }

//    var mip = hashMapOf(
//        "ItemList" to list
//    )







   // var db = Firebase.firestore

    var Launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { uri ->

            Selected_ImageState = uri





        }
    )




//    if(Selected_ImageState != null && nameState.isNotBlank() && CompanyState.isNotBlank() && PriceState.isNotBlank() && image_Id_Show != null) {
//
//
//
//
//
//
//    }


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        //verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize().background(Color.LightGray).verticalScroll(
            rememberScrollState()
        )
    ) {

        Spacer(Modifier.height(30.dp))




      //  Image( painter = painterResource(ImageState),contentDescription = null, modifier = Modifier.size(200.dp))

        AsyncImage(
            model = if(Selected_ImageState != null){
                Selected_ImageState
            }else{
                ImageState
            },contentDescription = null
            , modifier = Modifier.size(200.dp)
        )

       // OutlinedTextField(value = nameState, onValueChange = { nameState = it })

        Text(Selected_Cat_option_Value.toString())

        Spacer(Modifier.height(30.dp))

        Card(elevation = CardDefaults.cardElevation(30.dp), onClick = {

            Launcher.launch("image/*")

        }) {
            Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {

                Image(painter = painterResource(R.drawable.upimg), contentDescription = null, modifier = Modifier.size(40.dp))

                Spacer(Modifier.width(20.dp))

                Text("Upload Product Image ", modifier = Modifier)



            }
        }

        Spacer(Modifier.height(20.dp))

        var catList = remember {
            mutableStateListOf<categoryOptions>()
        }

        GlobalScope.launch (Dispatchers.IO){

            var tempList_CategoryList = supabase.postgrest.from("categoryList").select().decodeList<categoryOptions>()

            catList.addAll(tempList_CategoryList)

        }


        Card (modifier = Modifier.padding(start = 20.dp, end = 20.dp)){

            Column(modifier = Modifier.padding(start =10.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally,) {
                Text("Choose Category", fontWeight = FontWeight.Bold)
            }

            LazyRow(Modifier.padding(5.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {

               items(catList.size) { it ->

                    AssistChip(
                        onClick = {
                            cat_Option_State_Chips = it

                            Selected_Cat_option_Value = catList[cat_Option_State_Chips].category

                        },
                        label = {
                            Text(catList[it].category,
                                color = if (cat_Option_State_Chips == it) {
                                    Color.LightGray
                                } else {
                                    Color.Black
                                },
                                modifier = Modifier.padding(10.dp),
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        colors = AssistChipDefaults.assistChipColors(
                            if (cat_Option_State_Chips == it) {
                                Color.Black
                            } else {
                                Color.Transparent
                            }
                        ),
                        shape = RoundedCornerShape(30.dp)


                    )

                    Spacer(Modifier.width(25.dp))
                }

            }
        }




        Spacer(Modifier.height(20.dp))



        OutlinedTextField(value = nameState, onValueChange = { nameState = it }, label = { Text("Product Name") }
            , keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Next
            ),
            modifier = Modifier
        )

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(value = CompanyState, onValueChange = { CompanyState = it }, label = { Text("Product Company") }   , keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Next
        ),
         // modifier = Modifier.imePadding()
        )

        Spacer(Modifier.height(20.dp))


        OutlinedTextField(value = PriceState, onValueChange = { PriceState = it }, placeholder = { Text("Product Price") }, prefix = {
            Image(painter = painterResource(R.drawable.rupee),contentDescription = null, modifier = Modifier.padding(end = 10.dp).size(20.dp))
        }  , keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Done, keyboardType = KeyboardType.Number
        ),
           modifier = Modifier.imePadding()
        )


       // var dataStore = db.collection("ProNode").document("ProDocs")

        Spacer(Modifier.height(50.dp))
        Button(
            onClick = {



                if(Selected_ImageState != null && nameState.isNotBlank() && CompanyState.isNotBlank() && PriceState.isNotBlank() ) {

                    GlobalScope.launch(Dispatchers.Main) {

                        var job1 = launch(Dispatchers.IO) {
                            var nam = "image_${UUID.randomUUID()}_${System.currentTimeMillis()}.jpg"
                            var uploadedImg =
                                supabase.storage.from("Photos").upload(nam, Selected_ImageState!!)
                            image_Id_Show = nam
                        }

                        job1.join()




                        withContext(Dispatchers.Main) {

                            Toast.makeText(
                                context,
                                "Image uploaded Successfully",
                                Toast.LENGTH_LONG
                            )
                                .show()
                        }




                        if (Selected_ImageState != null && nameState.isNotBlank() && CompanyState.isNotBlank() && PriceState.isNotBlank() && image_Id_Show != null ) {

                            var job2 = launch(Dispatchers.IO) {

                                var mika = product(

                                    image = image_Id_Show.toString(),
                                    name = nameState,
                                    company = CompanyState,
                                    price = PriceState.toInt(),
                                    category = Selected_Cat_option_Value

                                )


                                var upload = supabase.postgrest["ProductList"].insert(

                                    mika
                                )


                            }

                            job2.join()



                            withContext(Dispatchers.Main) {

                                Toast.makeText(
                                    context,
                                    "Product listed Successfully",
                                    Toast.LENGTH_LONG
                                ).show()

                            }



                            Selected_ImageState = null
                            nameState = ""
                            CompanyState = ""
                            PriceState = ""


                        } else {

                            withContext(Dispatchers.Main) {

                                Toast.makeText(context, "something is wrong", Toast.LENGTH_LONG)
                                    .show()

                            }

                            Selected_ImageState = null
                            nameState = ""
                            CompanyState = ""
                            PriceState = ""
                        }
                    }

                }else{

                    Toast.makeText(context, "Please fill the product details!", Toast.LENGTH_LONG).show()


                }





            }
        ) {

            Text("send")

        }




//        Button(onClick = {
//
//            GlobalScope.launch(Dispatchers.IO) {
//
//
//
//            //    var get = supabase.storage.from("Photos").publicUrl(image_Id_Show)
//            }
//        }) {
//            Text("upload img")
//        }


//        Button(
//            onClick = {
//
//                GlobalScope.launch(Dispatchers.IO) {
//
//                    Selected_ImageState = supabase.storage.from("Photos")
//                        .publicUrl("image_49ed93b7-e35c-44a3-880f-2de0171f2a0e_1733074084804.jpg").toUri()
//
//                }
//
//            }
//        ) {
//            Text("get Img")
//        }
//
//
//    //   Log.d("TAG","${supabase.storage.from("ph")}")
//
//
//
//
//
//
//
      }

}

