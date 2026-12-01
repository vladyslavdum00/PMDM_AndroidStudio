package com.vladyslav.prueba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.vladyslav.prueba.ui.Content
import com.vladyslav.prueba.ui.myScaffold
import com.vladyslav.prueba.ui.theme.PruebaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PruebaTheme {
//                //Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Content(
//
//                        modifier = Modifier.padding(innerPadding)
//                    )
                myScaffold{
                    Text(text = "Artemka huy")
                }
                }
                }
            }
        }




