package com.example.activitylifecycleapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

class MainActivity : ComponentActivity() {

    private val tag = "MainActivityLifecycle"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(tag, "onCreate Called")

        setContent {
            Greeting()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(tag, "onStart Called")
    }

    override fun onResume() {
        super.onResume()
        Log.d(tag, "onResume Called")
    }

    override fun onPause() {
        super.onPause()
        Log.d(tag, "onPause Called")
    }

    override fun onStop() {
        super.onStop()
        Log.d(tag, "onStop Called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(tag, "onDestroy Called")
    }
}

@Composable
fun Greeting() {
    Text(text = "Activity Lifecycle")
}