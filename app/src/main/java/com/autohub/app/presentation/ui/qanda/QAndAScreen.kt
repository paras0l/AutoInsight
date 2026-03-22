package com.autohub.app.presentation.ui.qanda

import android.Manifest
import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.outlined.TrendingDown
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.KeyboardVoice
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewModelScope
import com.autohub.app.presentation.theme.BorderLight
import com.autohub.app.presentation.theme.GradientBlue
import com.autohub.app.presentation.theme.GradientBlueLight
import com.autohub.app.presentation.theme.GradientPurple
import com.autohub.app.presentation.theme.GradientPurpleDark
import com.autohub.app.presentation.theme.GradientPurpleLight
import com.autohub.app.presentation.theme.PrimaryOrange
import com.autohub.app.presentation.theme.PrimaryOrangeLight
import com.autohub.app.presentation.theme.TextPrimary
import com.autohub.app.presentation.theme.TextSecondary
import com.autohub.app.presentation.theme.TextTertiary
import com.autohub.app.presentation.viewmodel.QAndAUiState
import com.autohub.app.presentation.viewmodel.QAndAViewModel
import com.autohub.app.presentation.viewmodel.VoiceRecognitionUiState
import com.autohub.app.presentation.viewmodel.VoiceRecognitionViewModel
import com.autohub.app.presentation.viewmodel.VoiceRecordingState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class QuickQuestion(
    val carName: String,
    val imageUrl: String = ""
)

data class RankItem(
    val icon: ImageVector,
    val title: String,
    val color: Color
)

data class QuickAction(
    val icon: ImageVector,
    val title: String,
    val onClick: () -> Unit = {}
)

data class ChatMessage(
    val id: String,
    val content: String,
    val isFromUser: Boolean,
    val isTyping: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

data class HistoryItem(
    val id: String,
    val title: String,
    val timestamp: Long
)

object AIResponseGenerator {
    private val carBrandResponses = mapOf(
        "宝马" to "宝马作为德系豪华品牌，以出色的操控性和驾驶乐趣著称。\n\n🚗 推荐车型：3系（运动轿车）、5系（商务旗舰）、X3（豪华SUV）\n\n💰 预算建议：25-60万区间选择较多\n\n⚡ 选购建议：关注终端优惠力度，年底购车优惠更大",
        "奔驰" to "奔驰作为豪华品牌标杆，以舒适性和内饰豪华感闻名。\n\n🚗 推荐车型：C级（小S级）、E级（行政经典）、GLC（中型SUV）\n\n💰 预算建议：30-70万区间\n\n⚡ 选购建议：注重乘坐舒适度，后排空间表现优秀",
        "奥迪" to "奥迪以科技感和quattro四驱系统著称，是豪华品牌中的\"技术派\"。\n\n🚗 推荐车型：A4L（科技轿车）、A6L（商务旗舰）、Q5L（中型SUV）\n\n💰 预算建议：25-55万区间性价比高\n\n⚡ 选购建议：终端优惠大，性价比出色",
        "特斯拉" to "特斯拉是纯电动车的先驱者，以智能化体验和超充网络著称。\n\n🚗 推荐车型：Model 3（销量王）、Model Y（家用首选）\n\n⚡ 选购建议：关注FSD功能更新，城市通勤选标准续航即可\n\n🔋 续航表现：实际续航约NEDC的80%左右",
        "比亚迪" to "比亚迪是国产新能源领军品牌，DM-i超级混动技术领先。\n\n🚗 推荐车型：秦Plus DM-i（性价比）、汉DM-p（性能旗舰）、唐DM-i（家用大空间）\n\n⚡ 选购建议：预算15-25万区间，DM-i车型油耗低至4L/百公里\n\n🔋 优势：免购置税，绿牌不限行",
        "蔚来" to "蔚来是国产高端新能源品牌，以服务和换电模式著称。\n\n🚗 推荐车型：ET5（运动轿车）、ES6（中型SUV）、ES8（旗舰SUV）\n\n⚡ 选购建议：适合注重服务体验的用户\n\n🔋 特色：换电站遍布一二线城市，电池升级灵活",
        "坦克" to "坦克是长城旗下硬派越野品牌，非承载式车身+三把锁，越野能力强。\n\n🚗 推荐车型：坦克300（入门越野）、坦克500（豪华越野）\n\n⚡ 选购建议：越野爱好者首选，城市油耗较高\n\n🚙 特点：外观硬派，通过性强"
    )

    private val generalResponses = listOf(
        "这是个很好的问题！让我来帮你分析一下。\n\n1. 首先明确你的预算范围\n2. 其次考虑用车场景（通勤/家用/越野）\n3. 最后对比几款同价位车型\n\n你可以告诉我更多细节，比如：预算多少？需要轿车还是SUV？",
        "根据你的描述，我来给你几点建议：\n\n• 选车要看三大件：发动机、变速箱、底盘\n• 试驾很重要，舒适度因人而异\n• 关注保值率，德系豪华品牌相对保值\n\n还有什么具体问题吗？",
        "这个话题我了解一些！\n\n🚗 关键因素：品牌口碑、故障率、保养成本、保值率\n\n💡 建议：多看真实车主评价，少看厂商宣传\n\n可以告诉我你更关注哪方面？我帮你深入分析",
        "帮你整理一下这个话题的要点：\n\n1️⃣ 安全性是首要考虑因素\n2️⃣ 油耗直接影响后期使用成本\n3️⃣ 保值率影响未来换车成本\n4️⃣ 售后服务网点要覆盖你所在城市\n\n需要我针对某一点详细解答吗？"
    )

    private val keywordResponses = mapOf(
        listOf("油耗", "省油") to "省油是家用车的重要指标！\n\n⛽ 混动车型：秦Plus DM-i、卡罗拉双擎，油耗3-4L\n⚡ 纯电车型：每公里成本约0.1元\n⛽燃油轿车：轩逸、朗逸等，综合油耗6-7L\n\n建议：如果主要城市通勤，可以考虑混动或纯电车型，用车成本更低",
        listOf("新能源", "电车", "纯电", "电动车") to "新能源车正成为主流趋势！\n\n🔋 选购要点：\n• 续航：日常通勤400km足够\n• 充电：家充最省钱，商用快充补充\n• 电池：优先选三元锂，冬天衰减少\n\n推荐关注：特斯拉、比亚迪、蔚来、小鹏\n\n有具体价位需求吗？我帮你推荐",
        listOf("安全", "安全性") to "安全性绝对是选车的重要考量！\n\n🛡️ 推荐关注：\n• 中保研碰撞测试成绩\n• 主被动安全配置（主动刹车、车道偏离预警）\n• 气囊数量\n\n高安全性车型：沃尔沃全系、丰田TNGA车型、比亚迪汉\n\n预算多少？我帮你筛选安全评级高的车型",
        listOf("SUV", "越野", "空间") to "SUV空间大、视野好，是家用热门选择！\n\n🚗 类型选择：\n• 紧凑型SUV：15-20万逍客、CR-V\n• 中型SUV：25-35万汉兰达、理想L7\n• 硬派越野：坦克300、牧马人\n\n考虑四驱系统吗？城市SUV两驱够用，越野必须四驱",
        listOf("预算", "多少钱", "价格", "便宜", "性价比") to "预算直接决定可选范围！\n\n💰 价位参考：\n• 10万内：五菱Mini、比亚迪海鸥\n• 10-15万：秦Plus、卡罗拉\n• 15-25万：雅阁、凯美瑞、Model 3\n• 25-40万：BBA入门级\n• 40万+：二线豪华或新势力旗舰\n\n你的预算大概是多少区间？",
        listOf("保养", "维修", "费用", "成本") to "后期用车成本确实需要考虑！\n\n🔧 保养费用对比：\n• 豪华品牌：单次1000-3000元\n• 普通合资：单次500-1000元\n• 新能源：单次200-500元（保养项目少）\n\n⚡ 建议：选故障率低的车型能省不少维修费\n日系车故障率普遍较低，德系豪华品牌维修较贵"
    )

    fun generateResponse(userMessage: String): String {
        val lowerMessage = userMessage.lowercase()
        
        for ((keywords, response) in keywordResponses) {
            if (keywords.any { lowerMessage.contains(it) }) {
                return response
            }
        }
        
        for ((brand, response) in carBrandResponses) {
            if (lowerMessage.contains(brand.lowercase())) {
                return response
            }
        }
        
        return generalResponses.random()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QAndAScreen(
    onNavigateBack: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToNews: () -> Unit,
    onNavigateToQAndA: () -> Unit,
    onNavigateToCar: () -> Unit,
    onNavigateToProfile: () -> Unit,
    qAndAViewModel: QAndAViewModel = hiltViewModel(),
    voiceViewModel: VoiceRecognitionViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val voiceState by voiceViewModel.uiState.collectAsState()
    val qAndAState by qAndAViewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    var searchText by remember { mutableStateOf("") }
    var isVoiceMode by remember { mutableStateOf(false) }
    var showHistoryPanel by remember { mutableStateOf(false) }
    
    val chatMessages = qAndAState.chatMessages
    val isAiTyping = qAndAState.isAiTyping
    val historyItems = qAndAState.historyItems

    val voiceRecognitionManager = remember {
        VoiceRecognitionManager(
            context = context,
            onResult = { text ->
                voiceViewModel.onSpeechResult(text)
            },
            onError = { error ->
                voiceViewModel.onSpeechError(error)
            },
            onReadyForSpeech = {
                voiceViewModel.onReadyForSpeech()
            },
            onEndOfSpeech = {
                voiceViewModel.onEndOfSpeech()
            },
            onBeginningOfSpeech = {
                voiceViewModel.onStartRecordingInternal()
            },
            onRmsChanged = { amplitude ->
                voiceViewModel.updateAmplitude(amplitude)
            }
        )
    }

    DisposableEffect(Unit) {
        onDispose {
            voiceRecognitionManager.destroy()
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            isVoiceMode = true
            voiceRecognitionManager.startListening()
            voiceViewModel.startRecording()
        } else {
            scope.launch {
                snackbarHostState.showSnackbar("需要麦克风权限才能使用语音输入")
            }
        }
    }

    LaunchedEffect(voiceState.recognizedText) {
        if (voiceState.recognizedText.isNotEmpty()) {
            searchText = voiceState.recognizedText
            voiceViewModel.clearResult()
            isVoiceMode = false
            if (searchText.isNotBlank()) {
                qAndAViewModel.sendMessage(searchText)
                searchText = ""
            }
        }
    }

    LaunchedEffect(voiceState.errorMessage) {
        voiceState.errorMessage?.let { error ->
            snackbarHostState.showSnackbar(error)
            voiceViewModel.clearError()
        }
    }

    val chatListState = rememberLazyListState()

    LaunchedEffect(chatMessages.size) {
        if (chatMessages.isNotEmpty()) {
            chatListState.animateScrollToItem(chatMessages.size - 1)
        }
    }
    
    val quickQuestions = listOf(
        QuickQuestion("凯迪拉克 CT5"),
        QuickQuestion("宝马 3系"),
        QuickQuestion("宝马 M4"),
        QuickQuestion("捷豹 XEL"),
        QuickQuestion("坦克 300")
    )
    
    val rankItems = listOf(
        RankItem(Icons.Outlined.EmojiEvents, "销量榜", GradientPurple),
        RankItem(Icons.AutoMirrored.Outlined.TrendingDown, "降价榜", GradientBlue),
        RankItem(Icons.Outlined.Bolt, "电车榜", Color(0xFFFFC107)),
        RankItem(Icons.Outlined.LocalFireDepartment, "省油榜", Color(0xFF4CAF50)),
        RankItem(Icons.Outlined.Shield, "续航榜", Color(0xFF00BCD4)),
        RankItem(Icons.Outlined.Star, "热门榜", PrimaryOrange)
    )
    
    val quickActions = listOf(
        QuickAction(Icons.Filled.ElectricBolt, "AI 选车") {
            qAndAViewModel.sendMessage("帮我推荐一款适合家用的SUV，预算25万左右")
        },
        QuickAction(Icons.Filled.QrCodeScanner, "AI 识车") {
            qAndAViewModel.sendMessage("上传图片识别车型")
        },
        QuickAction(Icons.Filled.Mic, "估二手价") {
            qAndAViewModel.sendMessage("帮我评估一下二手车的价格")
        }
    )
    
    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = buildAnnotatedString {
                                    withStyle(SpanStyle(color = GradientPurpleDark)) {
                                        append("AI")
                                    }
                                    withStyle(SpanStyle(color = TextPrimary)) {
                                        append(" 选车")
                                    }
                                },
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onNavigateBack) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "返回"
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = { showHistoryPanel = true }) {
                            Icon(
                                imageVector = Icons.Filled.History,
                                contentDescription = "历史记录"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background
                    )
                )
            },
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                LazyColumn(
                    state = chatListState,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            Text(
                                text = "Hi ~ 我是你的选车助理✨",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "帮你解决一切跟车相关的问题",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                    }
                    
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                        ) {
                            Column {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(
                                            Brush.horizontalGradient(
                                                colors = listOf(GradientBlue, GradientBlueLight)
                                            )
                                        )
                                        .padding(12.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.EmojiEvents,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "试一试问问我，答案已写好",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color.White,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                }
                                
                                Spacer(modifier = Modifier.height(12.dp))
                                
                                LazyRow(
                                    contentPadding = PaddingValues(horizontal = 12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    items(quickQuestions) { question ->
                                        QuickQuestionCard(
                                            question = question,
                                            onClick = {
                                                qAndAViewModel.sendMessage("推荐${question.carName}")
                                            }
                                        )
                                    }
                                }
                                
                                Spacer(modifier = Modifier.height(12.dp))
                            }
                        }
                    }
                    
                    item {
                        Text(
                            text = "选车犯难？榜单有答案",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                    
                    item {
                        RankGrid(
                            rankItems = rankItems,
                            onRankClick = { rank ->
                                qAndAViewModel.sendMessage("给我介绍一下${rank.title}")
                            }
                        )
                    }
                    
                    item {
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    
                    items(chatMessages) { message ->
                        if (message.isTyping) {
                            TypingIndicator()
                        } else {
                            ChatBubble(message = message)
                        }
                    }
                }
                
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.background)
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        quickActions.forEach { action ->
                            QuickActionChip(
                                action = action,
                                onClick = action.onClick
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    if (isVoiceMode) {
                        VoiceInputButton(
                            voiceState = voiceState,
                            onVoiceStart = {
                                permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                            },
                            onVoiceEnd = {
                                voiceRecognitionManager.stopListening()
                                voiceViewModel.stopRecording()
                            },
                            onCancel = {
                                voiceRecognitionManager.cancel()
                                voiceViewModel.cancelRecording()
                                isVoiceMode = false
                            }
                        )
                    } else {
                        OutlinedTextField(
                            value = searchText,
                            onValueChange = { searchText = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = {
                                Text(
                                    text = "有什么问题尽管问我...",
                                    color = TextTertiary
                                )
                            },
                            shape = RoundedCornerShape(24.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PrimaryOrange,
                                unfocusedBorderColor = BorderLight,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White
                            ),
                            trailingIcon = {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    if (searchText.isNotBlank()) {
                                        IconButton(
                                            onClick = {
                                                qAndAViewModel.sendMessage(searchText)
                                                searchText = ""
                                            }
                                        ) {
                                            Icon(
                                                imageVector = Icons.AutoMirrored.Filled.Send,
                                                contentDescription = "发送",
                                                tint = PrimaryOrange
                                            )
                                        }
                                    }
                                    IconButton(onClick = { isVoiceMode = true }) {
                                        Icon(
                                            imageVector = Icons.Default.Mic,
                                            contentDescription = "语音输入",
                                            tint = PrimaryOrange
                                        )
                                    }
                                }
                            },
                            singleLine = false,
                            maxLines = 3
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Text(
                        text = "内容由AI生成",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextTertiary,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
        
        AnimatedVisibility(
            visible = showHistoryPanel,
            enter = slideInHorizontally(initialOffsetX = { it }) + fadeIn(),
            exit = slideOutHorizontally(targetOffsetX = { it }) + fadeOut()
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                // 全屏遮罩：点击非侧边栏区域关闭面板
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.3f))
                        .clickable { showHistoryPanel = false }
                )

                // 侧边栏（280dp）：用空 clickable 拦截事件，防止穿透到遮罩
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(280.dp)
                        .align(Alignment.CenterEnd)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { /* 消费点击，不关闭面板 */ }
                ) {
                    HistorySidePanel(
                        historyItems = historyItems,
                        onClose = { showHistoryPanel = false },
                        onLoadSession = { item ->
                            qAndAViewModel.loadSessionFromHistory(item)
                            showHistoryPanel = false
                        },
                        onDeleteHistory = { item ->
                            qAndAViewModel.deleteHistoryItem(item.id)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun VoiceInputButton(
    voiceState: VoiceRecognitionUiState,
    onVoiceStart: () -> Unit,
    onVoiceEnd: () -> Unit,
    onCancel: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    val waveAmplitude by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(300, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "waveAmplitude"
    )

    val isRecording = voiceState.recordingState == VoiceRecordingState.RECORDING
    val isProcessing = voiceState.recordingState == VoiceRecordingState.PROCESSING

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .scale(if (isRecording) pulseScale else 1f)
            .shadow(
                elevation = if (isRecording) 12.dp else 4.dp,
                shape = RoundedCornerShape(32.dp)
            )
            .clip(RoundedCornerShape(32.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) {
                if (isRecording) {
                    onVoiceEnd()
                } else if (!isProcessing) {
                    onVoiceStart()
                }
            },
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isRecording) PrimaryOrange else PrimaryOrange.copy(alpha = 0.9f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isProcessing) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.3f))
                    ) {
                        androidx.compose.animation.core.animateFloatAsState(
                            targetValue = waveAmplitude,
                            animationSpec = tween(200),
                            label = "processingWave"
                        ).let { animatedValue ->
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(4.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = animatedValue.value))
                            )
                        }
                    }
                    Text(
                        text = "识别中...",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Medium
                    )
                }
            } else if (isRecording) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        AudioWaveBar(
                            amplitude = voiceState.audioAmplitude,
                            isActive = true
                        )
                        Text(
                            text = "上滑取消",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f))
                            .clickable { onCancel() }
                            .padding(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "取消",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            } else {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Mic,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "按住说话",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
private fun AudioWaveBar(
    amplitude: Float,
    isActive: Boolean
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(5) { index ->
            val barHeight = if (isActive) {
                (amplitude * (1f - index * 0.15f)).coerceIn(0.2f, 1f)
            } else {
                0.3f + index * 0.1f
            }

            Box(
                modifier = Modifier
                    .width(3.dp)
                    .height((24 * barHeight).dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(Color.White)
            )
        }
    }
}

@Composable
private fun ChatBubble(
    message: ChatMessage
) {
    val isFromUser = message.isFromUser
    
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (isFromUser) Alignment.End else Alignment.Start
    ) {
        Box(
            modifier = Modifier
                .widthIn(max = 280.dp)
                .clip(
                    RoundedCornerShape(
                        topStart = 16.dp,
                        topEnd = 16.dp,
                        bottomStart = if (isFromUser) 16.dp else 4.dp,
                        bottomEnd = if (isFromUser) 4.dp else 16.dp
                    )
                )
                .background(
                    if (isFromUser) PrimaryOrange else Color.White
                )
                .padding(12.dp)
        ) {
            Text(
                text = message.content,
                style = MaterialTheme.typography.bodyMedium,
                color = if (isFromUser) Color.White else TextPrimary
            )
        }
        
        Spacer(modifier = Modifier.height(4.dp))
        
        Text(
            text = if (isFromUser) "你" else "AI助手",
            style = MaterialTheme.typography.labelSmall,
            color = TextTertiary
        )
    }
}

@Composable
private fun TypingIndicator(
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "typing")
    
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFF5F5F5))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(3) { index ->
            val delay = index * 150
            val alpha by infiniteTransition.animateFloat(
                initialValue = 0.3f,
                targetValue = 1f,
                animationSpec = infiniteRepeatable(
                    animation = tween(600, delayMillis = delay),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "dot$index"
            )
            
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(GradientPurpleDark.copy(alpha = alpha))
            )
        }
        
        Spacer(modifier = Modifier.width(8.dp))
        
        Text(
            text = "AI正在思考...",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
        )
    }
}

@Composable
private fun HistorySidePanel(
    historyItems: List<HistoryItem>,
    onClose: () -> Unit,
    onLoadSession: (HistoryItem) -> Unit,
    onDeleteHistory: (HistoryItem) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxHeight()
            .statusBarsPadding(),
        shadowElevation = 8.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // 标题栏 + 关闭按钮
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 4.dp, top = 8.dp, bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "历史记录",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                IconButton(onClick = onClose) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "关闭",
                        tint = TextSecondary
                    )
                }
            }

            if (historyItems.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Filled.History,
                            contentDescription = null,
                            tint = TextTertiary,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "暂无历史记录",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextTertiary
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(historyItems) { item ->
                        HistoryListItem(
                            item = item,
                            onClick = { onLoadSession(item) },
                            onDelete = { onDeleteHistory(item) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HistoryListItem(
    item: HistoryItem,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "刚刚",
                style = MaterialTheme.typography.bodySmall,
                color = TextTertiary
            )
        }
        IconButton(onClick = onDelete) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "删除",
                tint = TextTertiary,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun QuickQuestionCard(
    question: QuickQuestion,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(100.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF5F5F5)
        )
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                GradientPurple.copy(alpha = 0.2f),
                                GradientPurpleLight.copy(alpha = 0.2f)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = question.carName.take(2),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = GradientPurpleDark
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = question.carName,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun RankGrid(
    rankItems: List<RankItem>,
    onRankClick: (RankItem) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            rankItems.take(3).forEach { item ->
                RankCard(
                    item = item,
                    modifier = Modifier.weight(1f),
                    onClick = { onRankClick(item) }
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            rankItems.drop(3).forEach { item ->
                RankCard(
                    item = item,
                    modifier = Modifier.weight(1f),
                    onClick = { onRankClick(item) }
                )
            }
        }
    }
}

@Composable
private fun RankCard(
    item: RankItem,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(68.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(item.color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = null,
                    tint = item.color,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = item.title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = TextPrimary
            )
        }
    }
}

@Composable
private fun QuickActionChip(
    action: QuickAction,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF5F5F5)
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = action.icon,
                contentDescription = null,
                tint = PrimaryOrange,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = action.title,
                style = MaterialTheme.typography.bodyMedium,
                color = TextPrimary
            )
        }
    }
}
