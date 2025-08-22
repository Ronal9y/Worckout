package com.example.project236_2.Activity.IntroActivity

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.background
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.project236_2.R

@Composable
@Preview
fun IntroScreen(onStartClick: () -> Unit={}) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(id = R.color.mainColor))
    ) {
       item{ IntroHeader() }
       item{ IntroDescription() }
       item{ IntroActionButton(onStartClick) }
       item{ IntroFooter() }
    }
}