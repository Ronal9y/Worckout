package com.example.project236_2.Activity.IntroActivity

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project236_2.R

@Composable
@Preview
fun IntroActionButton(onStartClick:()->Unit={}){
    Button(onClick = onStartClick,
    shape = RoundedCornerShape(100.dp),
        colors = ButtonDefaults.buttonColors
            (containerColor = colorResource(R.color.orange)),
        modifier = Modifier.fillMaxSize().padding(16.dp).height(50.dp)
    ) {
        Text(
            text = "Empezar Ahora",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}