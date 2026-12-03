package com.vladyslav.vladyslavrickymortycards.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.vladyslav.vladyslavrickymortycards.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    navigateToOnboarding: () -> Unit,
) {
    LaunchedEffect(key1 = true) {
        delay(3000)
        navigateToOnboarding()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.main_background)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(R.drawable.carnet),
            contentDescription = "foto",
            modifier = Modifier.clip(RoundedCornerShape(30.dp))
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(text = "Vladyslav Dumynsky",
            style = MaterialTheme.typography.titleLarge,
            color = colorResource(R.color.titles))
    }
}