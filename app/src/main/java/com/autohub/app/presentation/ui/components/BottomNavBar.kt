package com.autohub.app.presentation.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Article
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.QuestionAnswer
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.autohub.app.presentation.theme.PrimaryOrange
import com.autohub.app.presentation.theme.SurfaceLight
import com.autohub.app.presentation.theme.TextTertiary

@Composable
fun BottomNavBar(
    currentRoute: String,
    onNavigateToHome: () -> Unit,
    onNavigateToNews: () -> Unit,
    onNavigateToQAndA: () -> Unit,
    onNavigateToCar: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 8.dp),
        color = SurfaceLight
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp)
                .height(64.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 首页
            NavItem(
                icon = Icons.Outlined.Home,
                label = "首页",
                isSelected = currentRoute == "home",
                onClick = onNavigateToHome
            )
            
            // 资讯
            NavItem(
                icon = Icons.Outlined.Article,
                label = "资讯",
                isSelected = currentRoute == "news",
                onClick = onNavigateToNews
            )
            
            // 问答 - FAB 样式（中间凸起）
            QAndAFab(
                icon = Icons.Outlined.QuestionAnswer,
                label = "问答",
                isSelected = currentRoute == "qanda",
                onClick = onNavigateToQAndA
            )
            
            // 看车
            NavItem(
                icon = Icons.Outlined.Visibility,
                label = "看车",
                isSelected = currentRoute == "car",
                onClick = onNavigateToCar
            )
            
            // 我的
            NavItem(
                icon = Icons.Outlined.Person,
                label = "我的",
                isSelected = currentRoute == "profile",
                onClick = onNavigateToProfile
            )
        }
    }
}

@Composable
private fun NavItem(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val animatedColor by animateColorAsState(
        targetValue = if (isSelected) PrimaryOrange else TextTertiary,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "navColor"
    )
    
    Column(
        modifier = Modifier
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 8.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            modifier = Modifier.size(24.dp),
            tint = animatedColor
        )
        // 只在选中态显示文字
        if (isSelected) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = animatedColor
            )
        }
    }
}

@Composable
private fun QAndAFab(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.1f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "fabScale"
    )
    
    val backgroundColor by animateColorAsState(
        targetValue = if (isSelected) PrimaryOrange else PrimaryOrange.copy(alpha = 0.9f),
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "fabBgColor"
    )
    
    Column(
        modifier = Modifier
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        // FAB 凸起区域
        Box(
            modifier = Modifier
                .scale(scale)
                .width(56.dp)
                .height(48.dp)
                .shadow(
                    elevation = if (isSelected) 8.dp else 6.dp,
                    shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 12.dp, bottomEnd = 12.dp)
                )
                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 12.dp, bottomEnd = 12.dp))
                .background(backgroundColor),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                modifier = Modifier.size(26.dp),
                tint = Color.White
            )
        }
        // 只在选中态显示文字
        if (isSelected) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = PrimaryOrange
            )
        }
    }
}
