package com.example.gghhj
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import android.util.Log
class Flag11 : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            val resultIntent = Intent().apply {
                putExtra("token", 1094795585)
            }
            setResult(42, resultIntent)
            Log.i("ATTACK SURGACE", "sended")
        }
    }