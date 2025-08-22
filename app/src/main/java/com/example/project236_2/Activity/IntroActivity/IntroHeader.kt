package com.example.project236_2.Activity.IntroActivity

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.project236_2.R

@Composable
fun IntroHeader(){
    Image(
        painter = painterResource(id= R.drawable.intro_pic),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier= Modifier.fillMaxSize()
    )
}