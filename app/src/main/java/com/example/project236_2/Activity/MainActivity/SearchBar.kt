package com.example.project236_2.Activity.MainActivity

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
// Removed: import android.graphics.fonts.FontStyle
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
// Removed: import androidx.compose.ui.layout.TestModifierUpdaterLayout // Likely unused
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle // Added Compose FontStyle
import com.example.project236_2.R // Assuming this is your project's R file

@Composable
fun SearchBar() {
    var searchText by remember { mutableStateOf("") }
    OutlinedTextField(
        value = searchText,
        onValueChange = { searchText = it },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .padding(horizontal = 16.dp),
        placeholder = {
            Text(
                text = "Search workout....",
                color = Color.White,
                fontStyle = FontStyle.Italic, // Corrected FontStyle
                fontSize = 16.sp
            )
        },
        trailingIcon = {
            Icon(
                painter = painterResource(R.drawable.search),
                contentDescription = "Search", // Added content description
                tint = Color.White
            )
        },
        singleLine = true,
        shape = RoundedCornerShape(100.dp)
    )
}