package com.autohub.app.presentation.ui.qanda

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Voice Recognition Manager using Android's built-in SpeechRecognizer
 */
class VoiceRecognitionManager(
    private val context: Context,
    private val onResult: (String) -> Unit,
    private val onError: (String) -> Unit,
    private val onReadyForSpeech: () -> Unit = {},
    private val onEndOfSpeech: () -> Unit = {},
    private val onBeginningOfSpeech: () -> Unit = {},
    private val onRmsChanged: (Float) -> Unit = {}
) {
    private var speechRecognizer: SpeechRecognizer? = null
    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _isProcessing = MutableStateFlow(false)
    val isProcessing: StateFlow<Boolean> = _isProcessing.asStateFlow()

    fun isAvailable(): Boolean = SpeechRecognizer.isRecognitionAvailable(context)

    fun startListening() {
        if (!isAvailable()) {
            onError("语音识别不可用")
            return
        }

        destroy() // Clean up any existing instance

        try {
            speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context)
            speechRecognizer?.setRecognitionListener(createRecognitionListener())
            
            val intent = createRecognizerIntent()
            speechRecognizer?.startListening(intent)
            _isListening.value = true
            _isProcessing.value = false
        } catch (e: Exception) {
            onError("语音识别启动失败: ${e.message}")
            destroy()
        }
    }

    fun stopListening() {
        _isListening.value = false
        _isProcessing.value = true
        speechRecognizer?.stopListening()
    }

    fun cancel() {
        _isListening.value = false
        _isProcessing.value = false
        speechRecognizer?.cancel()
    }

    fun destroy() {
        _isListening.value = false
        _isProcessing.value = false
        try {
            speechRecognizer?.destroy()
        } catch (e: Exception) {
            // Ignore
        }
        speechRecognizer = null
    }

    private fun createRecognizerIntent(): Intent {
        return Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "zh-CN") // Chinese
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "zh-CN")
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_MINIMUM_LENGTH_MILLIS, 1000L)
        }
    }

    private fun createRecognitionListener(): RecognitionListener {
        return object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                _isListening.value = true
                onReadyForSpeech()
            }

            override fun onBeginningOfSpeech() {
                onBeginningOfSpeech()
            }

            override fun onRmsChanged(rmsdB: Float) {
                // Convert dB to 0-1 range for visualization
                // Typical rmsdB ranges from -2 to -10
                val normalized = ((rmsdB + 10) / 10f).coerceIn(0f, 1f)
                onRmsChanged(normalized)
            }

            override fun onBufferReceived(buffer: ByteArray?) {}

            override fun onEndOfSpeech() {
                _isListening.value = false
                _isProcessing.value = true
                onEndOfSpeech()
            }

            override fun onError(error: Int) {
                _isListening.value = false
                _isProcessing.value = false

                val errorMessage = when (error) {
                    SpeechRecognizer.ERROR_AUDIO -> "音频录制错误"
                    SpeechRecognizer.ERROR_CLIENT -> "客户端错误"
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "权限不足"
                    SpeechRecognizer.ERROR_NETWORK -> "网络错误"
                    SpeechRecognizer.ERROR_NETWORK_TIMEOUT -> "网络超时"
                    SpeechRecognizer.ERROR_NO_MATCH -> "未识别到语音，请重试"
                    SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> "识别服务忙碌"
                    SpeechRecognizer.ERROR_SERVER -> "服务器错误"
                    SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "未检测到语音"
                    else -> "识别错误: $error"
                }
                onError(errorMessage)
            }

            override fun onResults(results: Bundle?) {
                _isProcessing.value = false
                
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                if (!matches.isNullOrEmpty()) {
                    val text = matches[0].trim()
                    if (text.isNotEmpty()) {
                        onResult(text)
                    } else {
                        onError("未识别到语音内容")
                    }
                } else {
                    onError("未识别到语音内容")
                }
            }

            override fun onPartialResults(partialResults: Bundle?) {
                // Partial results during speech - can update UI if needed
                val matches = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                if (!matches.isNullOrEmpty()) {
                    val partialText = matches[0]
                    // Could emit partial text for real-time display
                }
            }

            override fun onEvent(eventType: Int, params: Bundle?) {}
        }
    }
}
