package com.example.project236_2.Activity.MainActivity

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp
import com.example.project236_2.R

@Composable
fun MainBottomBar(){
    NavigationBar(containerColor = colorResource(R.color.darkBlue)) {
    val items= listOf(
        R.drawable.btn_1 to "Home",
        R.drawable.btn_2 to "Favorito",
        R.drawable.btn_3 to "Carrito",
        R.drawable.btn_4 to "Perfil"
    )
        items.forEach { (icon,label)->
            NavigationBarItem(
                selected = false,
                onClick = {},
                icon ={
                    Icon(
                        painter = painterResource(id=icon),
                        contentDescription = label,
                        tint = Color.White
                    )
                },
                label={
                    Text(text=label, color = Color.White, fontSize = 12.sp )
                }
            )
        }
    }
}