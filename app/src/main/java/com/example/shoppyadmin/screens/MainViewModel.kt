package com.example.shoppyadmin.screens

import androidx.lifecycle.ViewModel
import kotlinx.serialization.Serializable

class MainViewModel:ViewModel() {



}


@Serializable
data class  product(val id:Int? = null,val  image:String,val name :String, val company:String , val price:Int,val category:String)

@Serializable
data class categoryOptions(var id: Int? = null, var category: String)