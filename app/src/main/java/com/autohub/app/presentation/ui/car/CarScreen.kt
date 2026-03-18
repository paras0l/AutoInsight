package com.autohub.app.presentation.ui.car

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.autohub.app.domain.model.Car
import com.autohub.app.presentation.theme.PrimaryOrange
import com.autohub.app.presentation.ui.components.BottomNavBar
import com.autohub.app.presentation.viewmodel.CarViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarScreen(
    onNavigateBack: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToNews: () -> Unit,
    onNavigateToQAndA: () -> Unit,
    onNavigateToCommunity: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToCarDetail: (Int) -> Unit,
    viewModel: CarViewModel = hiltViewModel()
) {
    val carList by viewModel.carList.collectAsState(initial = emptyList())
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "看车",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            BottomNavBar(
                currentRoute = "car",
                onNavigateToHome = onNavigateToHome,
                onNavigateToNews = onNavigateToNews,
                onNavigateToQAndA = onNavigateToQAndA,
                onNavigateToCar = { },
                onNavigateToProfile = onNavigateToProfile
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            FilterSection(
                selectedLevel = uiState.selectedLevel,
                selectedEnergyType = uiState.selectedEnergyType,
                onLevelSelected = { level ->
                    viewModel.searchCars(level = level)
                },
                onEnergyTypeSelected = { energyType ->
                    viewModel.searchCars(energyType = energyType)
                }
            )

            CarList(
                cars = carList,
                onCarClick = { car -> onNavigateToCarDetail(car.id) },
                onFavoriteClick = { carId ->
                    viewModel.toggleFavorite(carId)
                }
            )
        }
    }
}

@Composable
private fun FilterSection(
    selectedLevel: String?,
    selectedEnergyType: String?,
    onLevelSelected: (String?) -> Unit,
    onEnergyTypeSelected: (String?) -> Unit
) {
    val levels = listOf("全部", "微型车", "紧凑型", "中型车", "中大型车", "SUV", "MPV")
    val energyTypes = listOf("全部", "汽油", "柴油", "纯电动", "插电混动", "油电混动")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = "级别",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(levels) { level ->
                val isSelected = (level == "全部" && selectedLevel == null) ||
                        level == selectedLevel
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        onLevelSelected(if (level == "全部") null else level)
                    },
                    label = { Text(level) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PrimaryOrange,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "能源类型",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(energyTypes) { energyType ->
                val isSelected = (energyType == "全部" && selectedEnergyType == null) ||
                        energyType == selectedEnergyType
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        onEnergyTypeSelected(if (energyType == "全部") null else energyType)
                    },
                    label = { Text(energyType) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PrimaryOrange,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }
    }
}

@Composable
private fun CarList(
    cars: List<Car>,
    onCarClick: (Car) -> Unit,
    onFavoriteClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(
            items = cars,
            key = { it.id }
        ) { car ->
            CarCard(
                car = car,
                onClick = { onCarClick(car) },
                onFavoriteClick = { onFavoriteClick(car.id) }
            )
        }
    }
}

@Composable
private fun CarCard(
    car: Car,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = car.imageUrl,
                contentDescription = car.name,
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = car.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "${car.level} · ${car.energyType}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "${car.priceMin.toInt()}-${car.priceMax.toInt()}万",
                    style = MaterialTheme.typography.titleMedium,
                    color = PrimaryOrange,
                    fontWeight = FontWeight.Bold
                )
            }

            IconButton(onClick = onFavoriteClick) {
                Icon(
                    imageVector = if (car.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "收藏",
                    tint = if (car.isFavorite) PrimaryOrange else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
