package com.example.studyplanner2


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.studyplanner2.ui.theme.StudyPlanner2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createReminderChannel(this)
        scheduleDailyReminder(this)
        enableEdgeToEdge()
        setContent {
            StudyPlanner2Theme {
                TodayRoute()
            }
        }
    }
}