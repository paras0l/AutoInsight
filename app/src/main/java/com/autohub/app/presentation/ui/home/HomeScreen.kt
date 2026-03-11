package com.autohub.app.presentation.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.autohub.app.presentation.ui.components.BottomNavBar
import com.autohub.app.presentation.ui.components.SearchBar
import com.autohub.app.presentation.ui.home.components.BannerSection
import com.autohub.app.presentation.ui.home.components.NewsSection
import com.autohub.app.presentation.ui.home.components.QuickEntranceSection

@Composable
fun HomeScreen(
    onNavigateToNews: () -> Unit,
    onNavigateToCar: () -> Unit,
    onNavigateToCommunity: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToNewsDetail: (Int) -> Unit,
    onNavigateToCarDetail: (Int) -> Unit,
    onSearchClick: () -> Unit
) {
    Scaffold(
        bottomBar = {
            BottomNavBar(
                currentRoute = "home",
                onNavigateToHome = { },
                onNavigateToNews = onNavigateToNews,
                onNavigateToCar = onNavigateToCar,
                onNavigateToCommunity = onNavigateToCommunity,
                onNavigateToProfile = onNavigateToProfile
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SearchBar(
                onClick = onSearchClick,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
            
            BannerSection(
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            
            QuickEntranceSection(
                onSelectCar = onNavigateToCar,
                onInquiry = { },
                onCommunity = onNavigateToCommunity,
                onService = { },
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            
            NewsSection(
                onNewsClick = { },
                onMoreClick = onNavigateToNews,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}
