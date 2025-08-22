package com.example.project236_2.Activity.WorkoutActivity

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project236_2.Model.Workout
import com.example.project236_2.R

class WorkoutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       val workout=intent.getSerializableExtra("object") as Workout
        setContent{
          WorkoutScreen(
              workout = workout,
              onBack = {finish()},
              onStart = {}
          )
        }
    }
}