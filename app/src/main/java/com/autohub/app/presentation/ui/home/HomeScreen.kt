package com.autohub.app.presentation.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.autohub.app.R
import com.autohub.app.presentation.ui.components.BottomNavBar
import com.autohub.app.presentation.ui.components.SearchBar
import com.autohub.app.presentation.ui.home.components.BannerSection
import com.autohub.app.presentation.ui.home.components.NewsSection
import com.autohub.app.presentation.ui.home.components.QuickEntranceSection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToNews: () -> Unit,
    onNavigateToQAndA: () -> Unit,
    onNavigateToCar: () -> Unit,
    onNavigateToCommunity: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToNewsDetail: (Int) -> Unit,
    onNavigateToCarDetail: (Int) -> Unit,
    onSearchClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.logo),
                            contentDescription = "Logo",
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "AutoHub",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            BottomNavBar(
                currentRoute = "home",
                onNavigateToHome = { },
                onNavigateToNews = onNavigateToNews,
                onNavigateToQAndA = onNavigateToQAndA,
                onNavigateToCar = onNavigateToCar,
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
