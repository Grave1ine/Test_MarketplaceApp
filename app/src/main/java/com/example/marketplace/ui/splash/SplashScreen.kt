package com.example.marketplace.ui.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.marketplace.R


@Composable
fun SplashScreen(viewModel: SplashViewModel, onFinished: () -> Unit) {
    val scale = remember { Animatable(1f) }
    val loadingFinished by viewModel.loadingFinished.collectAsState()

    LaunchedEffect(true) {
        scale.animateTo(
            targetValue = 1.5f,
            animationSpec = tween(1000, easing = LinearOutSlowInEasing)
        )
        if (loadingFinished) onFinished()
    }

    Box(
        modifier = Modifier.fillMaxSize().background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.repair_shop),
            contentDescription = null,
            modifier = Modifier.scale(scale.value)
        )
    }
}