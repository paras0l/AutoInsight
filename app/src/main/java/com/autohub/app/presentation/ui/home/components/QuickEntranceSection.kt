package com.autohub.app.presentation.ui.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Handyman
import androidx.compose.material.icons.filled.RequestQuote
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.autohub.app.presentation.theme.BackgroundLight
import com.autohub.app.presentation.theme.PrimaryOrange
import com.autohub.app.presentation.theme.TextPrimary

@Composable
fun QuickEntranceSection(
    onSelectCar: () -> Unit,
    onInquiry: () -> Unit,
    onCommunity: () -> Unit,
    onService: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(BackgroundLight)
            .padding(20.dp),
        color = BackgroundLight
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            EntranceItem(
                icon = Icons.Default.DirectionsCar,
                label = "选车",
                onClick = onSelectCar
            )
            EntranceItem(
                icon = Icons.Default.RequestQuote,
                label = "询价",
                onClick = onInquiry
            )
            EntranceItem(
                icon = Icons.Default.Forum,
                label = "社区",
                onClick = onCommunity
            )
            EntranceItem(
                icon = Icons.Default.Handyman,
                label = "服务",
                onClick = onService
            )
        }
    }
}

@Composable
private fun EntranceItem(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            modifier = Modifier.size(32.dp),
            tint = PrimaryOrange
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = TextPrimary
        )
    }
}
