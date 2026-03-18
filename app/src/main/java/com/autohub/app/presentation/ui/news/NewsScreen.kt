package com.autohub.app.presentation.ui.news

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.autohub.app.domain.model.News
import com.autohub.app.presentation.theme.PrimaryOrange
import com.autohub.app.presentation.ui.components.BottomNavBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsScreen(
    onNavigateBack: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToQAndA: () -> Unit,
    onNavigateToCar: () -> Unit,
    onNavigateToCommunity: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToNewsDetail: (Int) -> Unit
) {
    var selectedCategory by remember { mutableStateOf("recommend") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "资讯",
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
                currentRoute = "news",
                onNavigateToHome = onNavigateToHome,
                onNavigateToNews = { },
                onNavigateToQAndA = onNavigateToQAndA,
                onNavigateToCar = onNavigateToCar,
                onNavigateToProfile = onNavigateToProfile
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            CategorySection(
                selectedCategory = selectedCategory,
                onCategorySelected = { selectedCategory = it }
            )

            NewsList(
                news = sampleNews,
                onNewsClick = { news -> onNavigateToNewsDetail(news.id) }
            )
        }
    }
}

@Composable
private fun CategorySection(
    selectedCategory: String,
    onCategorySelected: (String) -> Unit
) {
    val categories = listOf(
        "recommend" to "推荐",
        "hot" to "热点",
        "video" to "视频",
        "new" to "新车",
        "review" to "评测"
    )

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(categories) { (key, label) ->
            FilterChip(
                selected = selectedCategory == key,
                onClick = { onCategorySelected(key) },
                label = { Text(label) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = PrimaryOrange,
                    selectedLabelColor = Color.White
                )
            )
        }
    }
}

@Composable
private fun NewsList(
    news: List<News>,
    onNewsClick: (News) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(news) { item ->
            NewsCard(
                news = item,
                onClick = { onNewsClick(item) }
            )
        }
    }
}

@Composable
private fun NewsCard(
    news: News,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            AsyncImage(
                model = news.coverUrl,
                contentDescription = news.title,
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
                    text = news.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                news.summary?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .background(
                                color = PrimaryOrange.copy(alpha = 0.1f),
                                shape = RoundedCornerShape(4.dp)
                            )
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = news.category,
                            style = MaterialTheme.typography.labelSmall,
                            color = PrimaryOrange
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Icon(
                        imageVector = Icons.Default.Visibility,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.width(4.dp))

                    Text(
                        text = "${news.viewCount}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

private val sampleNews = listOf(
    News(
        id = 1,
        title = "2024款特斯拉Model Y正式发布，续航突破700公里",
        summary = "特斯拉今日正式发布2024款Model Y，新车在外观、内饰、续航等方面都有显著提升...",
        coverUrl = null,
        authorId = 1,
        category = "新车",
        tags = listOf("特斯拉", "Model Y", "电动车"),
        viewCount = 12580,
        commentCount = 342,
        publishedAt = System.currentTimeMillis(),
        isFavorite = false
    ),
    News(
        id = 2,
        title = "比亚迪汉EV对比特斯拉Model 3，谁更值得买？",
        summary = "两款热门电动轿车全面对比，从续航、性能、价格等多个维度分析...",
        coverUrl = null,
        authorId = 2,
        category = "评测",
        tags = listOf("比亚迪", "特斯拉", "对比"),
        viewCount = 8960,
        commentCount = 567,
        publishedAt = System.currentTimeMillis(),
        isFavorite = true
    ),
    News(
        id = 3,
        title = "国内油价再次上调，92号汽油突破8元大关",
        summary = "根据国家发改委消息，自今日零时起，国内成品油价格再次上调...",
        coverUrl = null,
        authorId = 3,
        category = "热点",
        tags = listOf("油价", "新闻"),
        viewCount = 56230,
        commentCount = 1205,
        publishedAt = System.currentTimeMillis(),
        isFavorite = false
    ),
    News(
        id = 4,
        title = "宝马新一代5系国内上市，售价43.99万起",
        summary = "宝马全新一代5系长轴距版正式上市，提供燃油和插电混动两种动力...",
        coverUrl = null,
        authorId = 4,
        category = "新车",
        tags = listOf("宝马", "5系", "豪华车"),
        viewCount = 7890,
        commentCount = 234,
        publishedAt = System.currentTimeMillis(),
        isFavorite = false
    ),
    News(
        id = 5,
        title = "冬季用车注意事项，这5点一定要知道",
        summary = "随着气温下降，车辆使用也需要特别注意，以下是冬季用车的重要提示...",
        coverUrl = null,
        authorId = 5,
        category = "用车",
        tags = listOf("冬季", "用车知识"),
        viewCount = 3450,
        commentCount = 89,
        publishedAt = System.currentTimeMillis(),
        isFavorite = false
    )
)
