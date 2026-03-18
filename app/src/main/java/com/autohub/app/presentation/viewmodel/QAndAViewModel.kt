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
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class QAndAUiState(
    val chatMessages: List<ChatMessage> = listOf(
        ChatMessage("1", "你好！有什么关于汽车的问题可以问我，比如选车、购车、用车等。", false)
    ),
    val historyItems: List<HistoryItem> = emptyList(),
    val isAiTyping: Boolean = false,
    val isLoading: Boolean = true
)

@HiltViewModel
class QAndAViewModel @Inject constructor(
    private val chatHistoryRepository: ChatHistoryRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(QAndAUiState())
    val uiState: StateFlow<QAndAUiState> = _uiState.asStateFlow()
    
    init {
        loadHistory()
    }
    
    private fun loadHistory() {
        viewModelScope.launch {
            chatHistoryRepository.chatMessages.collect { messages ->
                if (messages.isNotEmpty()) {
                    _uiState.value = _uiState.value.copy(
                        chatMessages = messages,
                        isLoading = false
                    )
                } else {
                    _uiState.value = _uiState.value.copy(isLoading = false)
                }
            }
        }
        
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
        
        saveMessages(updatedMessages.filter { !it.isTyping })
        
        saveToHistory(text)
        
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
            
            saveMessages(finalMessages)
        }
    }
    
    private fun saveToHistory(text: String) {
        viewModelScope.launch {
            val historyItem = HistoryItem(
                id = System.currentTimeMillis().toString(),
                title = text.take(50),
                timestamp = System.currentTimeMillis()
            )
            chatHistoryRepository.saveHistoryItem(historyItem)
        }
    }
    
    private fun saveMessages(messages: List<ChatMessage>) {
        viewModelScope.launch {
            chatHistoryRepository.saveChatMessages(messages)
        }
    }
    
    fun deleteHistoryItem(id: String) {
        viewModelScope.launch {
            chatHistoryRepository.deleteHistoryItem(id)
        }
    }
    
    fun loadChatFromHistory(historyItem: HistoryItem) {
        viewModelScope.launch {
            chatHistoryRepository.chatMessages.collect { allMessages ->
                if (allMessages.any { it.content.contains(historyItem.title, ignoreCase = true) }) {
                    _uiState.value = _uiState.value.copy(chatMessages = allMessages)
                }
            }
        }
    }
    
    fun clearAllHistory() {
        viewModelScope.launch {
            chatHistoryRepository.clearAllHistory()
            _uiState.value = _uiState.value.copy(
                chatMessages = listOf(
                    ChatMessage("1", "你好！有什么关于汽车的问题可以问我，比如选车、购车、用车等。", false)
                ),
                historyItems = emptyList()
            )
        }
    }
}
