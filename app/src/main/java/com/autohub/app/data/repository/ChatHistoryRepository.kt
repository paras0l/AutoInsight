package com.autohub.app.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.autohub.app.presentation.ui.qanda.ChatMessage
import com.autohub.app.presentation.ui.qanda.HistoryItem
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.chatDataStore: DataStore<Preferences> by preferencesDataStore(name = "chat_preferences")

@Singleton
class ChatHistoryRepository @Inject constructor(
    @ApplicationContext private val context: Context,
    private val gson: Gson
) {
    private val historyItemsKey = stringPreferencesKey("history_items")

    // ─── 历史条目列表 ───────────────────────────────────────────────

    val historyItems: Flow<List<HistoryItem>> = context.chatDataStore.data.map { preferences ->
        val json = preferences[historyItemsKey] ?: "[]"
        try {
            val type = object : TypeToken<List<HistoryItemData>>() {}.type
            val dataList: List<HistoryItemData> = gson.fromJson(json, type)
            dataList.map { it.toHistoryItem() }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun saveHistoryItem(item: HistoryItem) {
        context.chatDataStore.edit { preferences ->
            val json = preferences[historyItemsKey] ?: "[]"
            val type = object : TypeToken<MutableList<HistoryItemData>>() {}.type
            val dataList: MutableList<HistoryItemData> = try {
                gson.fromJson(json, type) ?: mutableListOf()
            } catch (e: Exception) {
                mutableListOf()
            }

            val existing = dataList.indexOfFirst { it.id == item.id }
            if (existing >= 0) {
                dataList[existing] = HistoryItemData.fromHistoryItem(item)
            } else {
                dataList.add(0, HistoryItemData.fromHistoryItem(item))
            }

            if (dataList.size > 50) {
                dataList.removeAt(dataList.lastIndex)
            }

            preferences[historyItemsKey] = gson.toJson(dataList)
        }
    }

    suspend fun deleteHistoryItem(id: String) {
        context.chatDataStore.edit { preferences ->
            val json = preferences[historyItemsKey] ?: "[]"
            val type = object : TypeToken<MutableList<HistoryItemData>>() {}.type
            val dataList: MutableList<HistoryItemData> = try {
                gson.fromJson(json, type) ?: mutableListOf()
            } catch (e: Exception) {
                mutableListOf()
            }
            dataList.removeAll { it.id == id }
            preferences[historyItemsKey] = gson.toJson(dataList)
        }
    }

    // ─── 按会话 ID 存取消息 ─────────────────────────────────────────

    /** 每个会话用独立的 key 保存消息，key = "session_<sessionId>" */
    private fun sessionKey(sessionId: String) = stringPreferencesKey("session_$sessionId")

    suspend fun saveSessionMessages(sessionId: String, messages: List<ChatMessage>) {
        context.chatDataStore.edit { preferences ->
            val dataList = messages.filter { !it.isTyping }.map { ChatMessageData.fromChatMessage(it) }
            preferences[sessionKey(sessionId)] = gson.toJson(dataList)
        }
    }

    suspend fun loadSessionMessages(sessionId: String): List<ChatMessage> {
        val prefs = context.chatDataStore.data.first()
        val json = prefs[sessionKey(sessionId)] ?: "[]"
        return try {
            val type = object : TypeToken<List<ChatMessageData>>() {}.type
            val dataList: List<ChatMessageData> = gson.fromJson(json, type)
            dataList.map { it.toChatMessage() }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun deleteSessionMessages(sessionId: String) {
        context.chatDataStore.edit { preferences ->
            preferences.remove(sessionKey(sessionId))
        }
    }

    // ─── 全部清除 ───────────────────────────────────────────────────

    suspend fun clearAllHistory() {
        // 先读出所有历史 id，逐个删除会话消息
        val items = historyItems.first()
        context.chatDataStore.edit { preferences ->
            items.forEach { preferences.remove(sessionKey(it.id)) }
            preferences[historyItemsKey] = "[]"
        }
    }
}

// ─── 数据传输对象 ─────────────────────────────────────────────────────

private data class ChatMessageData(
    val id: String,
    val content: String,
    val isFromUser: Boolean,
    val timestamp: Long
) {
    fun toChatMessage() = ChatMessage(
        id = id,
        content = content,
        isFromUser = isFromUser,
        isTyping = false,
        timestamp = timestamp
    )

    companion object {
        fun fromChatMessage(msg: ChatMessage) = ChatMessageData(
            id = msg.id,
            content = msg.content,
            isFromUser = msg.isFromUser,
            timestamp = msg.timestamp
        )
    }
}

private data class HistoryItemData(
    val id: String,
    val title: String,
    val timestamp: Long
) {
    fun toHistoryItem() = HistoryItem(
        id = id,
        title = title,
        timestamp = timestamp
    )

    companion object {
        fun fromHistoryItem(item: HistoryItem) = HistoryItemData(
            id = item.id,
            title = item.title,
            timestamp = item.timestamp
        )
    }
}
