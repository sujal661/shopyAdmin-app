package com.example.shoppyadmin.converters

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun StringUP(Text:String):String {

    return  Text.lowercase().replaceFirstChar {
        it.uppercase()
    }

}