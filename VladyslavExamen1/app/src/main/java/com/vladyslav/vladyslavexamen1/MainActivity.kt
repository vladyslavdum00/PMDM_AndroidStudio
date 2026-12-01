package com.vladyslav.vladyslavexamen1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.vladyslav.vladyslavexamen1.ui.exercise1.Exercise1
import com.vladyslav.vladyslavexamen1.ui.exercise2.Exercise2
import com.vladyslav.vladyslavexamen1.ui.exercise3.Exercise3
import com.vladyslav.vladyslavexamen1.ui.theme.VladyslavExamen1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VladyslavExamen1Theme {
                Exercise1()
               Exercise2()
                Exercise3()
            }
        }
    }
}

