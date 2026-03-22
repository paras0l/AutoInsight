package com.autohub.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.autohub.app.data.repository.ChatHistoryRepository
import com.autohub.app.presentation.ui.qanda.AIResponseGenerator
import com.autohub.app.presentation.ui.qanda.ChatMessage
import com.autohub.app.presentation.ui.qanda.HistoryItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import java.util.UUID
import javax.inject.Inject

data class QAndAUiState(
    // 当前显示的消息列表（空 = 新会话欢迎状态）
    val chatMessages: List<ChatMessage> = emptyList(),
    val historyItems: List<HistoryItem> = emptyList(),
    val isAiTyping: Boolean = false,
    // 正在浏览的历史会话ID，null 表示全新会话
    val activeSessionId: String? = null
)

@HiltViewModel
class QAndAViewModel @Inject constructor(
    private val chatHistoryRepository: ChatHistoryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(QAndAUiState())
    val uiState: StateFlow<QAndAUiState> = _uiState.asStateFlow()

    // 当前会话 ID 和开始时间，每次打开页面新建
    private var currentSessionId: String = UUID.randomUUID().toString()
    private var sessionStartTime: Long = System.currentTimeMillis()

    init {
        loadHistoryList()
    }

    /** 仅加载历史记录列表，不恢复聊天消息 */
    private fun loadHistoryList() {
        viewModelScope.launch {
            chatHistoryRepository.historyItems.collect { items ->
                _uiState.value = _uiState.value.copy(historyItems = items)
            }
        }
    }

    fun sendMessage(text: String) {
        if (text.isBlank()) return

        val userMessage = ChatMessage(
            id = System.currentTimeMillis().toString(),
            content = text,
            isFromUser = true
        )

        val typingMessage = ChatMessage(
            id = "typing-${System.currentTimeMillis()}",
            content = "",
            isFromUser = false,
            isTyping = true
        )

        val updatedMessages = _uiState.value.chatMessages + userMessage + typingMessage
        _uiState.value = _uiState.value.copy(
            chatMessages = updatedMessages,
            isAiTyping = true
        )

        viewModelScope.launch {
            val responseDelay = (1500L..3500L).random()
            delay(responseDelay)

            val aiResponse = ChatMessage(
                id = (System.currentTimeMillis() + 1).toString(),
                content = AIResponseGenerator.generateResponse(text),
                isFromUser = false
            )

            val finalMessages = _uiState.value.chatMessages.filter { !it.isTyping } + aiResponse
            _uiState.value = _uiState.value.copy(
                chatMessages = finalMessages,
                isAiTyping = false
            )
        }
    }

    /**
     * 点击历史记录条目，加载对应会话消息。
     */
    fun loadSessionFromHistory(item: HistoryItem) {
        viewModelScope.launch {
            val messages = chatHistoryRepository.loadSessionMessages(item.id)
            _uiState.value = _uiState.value.copy(
                chatMessages = messages,
                activeSessionId = item.id
            )
        }
    }

    /**
     * 开启新会话（清空当前显示，分配新 sessionId）。
     */
    fun startNewSession() {
        currentSessionId = UUID.randomUUID().toString()
        sessionStartTime = System.currentTimeMillis()
        _uiState.value = _uiState.value.copy(
            chatMessages = emptyList(),
            activeSessionId = null
        )
    }

    fun deleteHistoryItem(id: String) {
        viewModelScope.launch {
            chatHistoryRepository.deleteHistoryItem(id)
            chatHistoryRepository.deleteSessionMessages(id)
            if (_uiState.value.activeSessionId == id) {
                startNewSession()
            }
        }
    }

    fun clearAllHistory() {
        viewModelScope.launch {
            chatHistoryRepository.clearAllHistory()
            _uiState.value = _uiState.value.copy(
                chatMessages = emptyList(),
                historyItems = emptyList(),
                activeSessionId = null
            )
        }
    }

    /**
     * ViewModel 销毁时（退出页面）同步保存当前会话到历史。
     * 使用 runBlocking 确保在 viewModelScope 取消前完成写入。
     */
    override fun onCleared() {
        super.onCleared()
        val messages = _uiState.value.chatMessages.filter { !it.isTyping }
        val userMessages = messages.filter { it.isFromUser }
        // 没有用户消息、或正在浏览已存的历史会话，不保存
        if (userMessages.isEmpty() || _uiState.value.activeSessionId != null) return

        val title = userMessages.first().content.take(30)
        runBlocking {
            val historyItem = HistoryItem(
                id = currentSessionId,
                title = title,
                timestamp = sessionStartTime
            )
            chatHistoryRepository.saveHistoryItem(historyItem)
            chatHistoryRepository.saveSessionMessages(currentSessionId, messages)
        }
    }
}
