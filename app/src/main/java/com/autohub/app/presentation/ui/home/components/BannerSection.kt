package com.autohub.app.presentation.ui.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.autohub.app.presentation.theme.GradientEnd
import com.autohub.app.presentation.theme.GradientStart
import com.autohub.app.presentation.theme.SurfaceLight

@Composable
fun BannerSection(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(128.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(GradientStart, GradientEnd)
                )
            )
            .padding(20.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "新能源购车季",
                style = MaterialTheme.typography.headlineLarge,
                color = SurfaceLight
            )
            Text(
                text = "享万元补贴，点击了解详情",
                style = MaterialTheme.typography.bodyLarge,
                color = SurfaceLight.copy(alpha = 0.9f)
            )
        }
    }
}
