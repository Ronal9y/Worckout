package com.example.project236_2.Activity.WorkoutActivity

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.project236_2.Model.Lession


@Composable
fun ExerciseList(lession:List <Lession>){
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        lession.forEach { lession->
            LessonRow(lession)
        }
    }
}