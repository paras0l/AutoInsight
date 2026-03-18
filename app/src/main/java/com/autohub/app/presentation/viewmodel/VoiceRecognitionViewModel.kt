package com.autohub.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class VoiceRecordingState {
    IDLE,
    RECORDING,
    PROCESSING
}

data class VoiceRecognitionUiState(
    val recordingState: VoiceRecordingState = VoiceRecordingState.IDLE,
    val recognizedText: String = "",
    val errorMessage: String? = null,
    val audioAmplitude: Float = 0f,
    val showCancelHint: Boolean = false
)

@HiltViewModel
class VoiceRecognitionViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(VoiceRecognitionUiState())
    val uiState: StateFlow<VoiceRecognitionUiState> = _uiState.asStateFlow()

    private var amplitudeJob: Job? = null

    fun startRecording() {
        _uiState.update {
            it.copy(
                recordingState = VoiceRecordingState.RECORDING,
                errorMessage = null,
                recognizedText = "",
                showCancelHint = true
            )
        }
    }

    fun stopRecording() {
        _uiState.update {
            it.copy(
                recordingState = VoiceRecordingState.PROCESSING,
                showCancelHint = false
            )
        }
    }

    fun cancelRecording() {
        amplitudeJob?.cancel()
        _uiState.update {
            VoiceRecognitionUiState()
        }
    }

    fun onSpeechResult(text: String) {
        amplitudeJob?.cancel()
        _uiState.update {
            it.copy(
                recordingState = VoiceRecordingState.IDLE,
                recognizedText = text,
                audioAmplitude = 0f
            )
        }
    }

    fun onSpeechError(error: String) {
        amplitudeJob?.cancel()
        _uiState.update {
            it.copy(
                recordingState = VoiceRecordingState.IDLE,
                errorMessage = error,
                audioAmplitude = 0f
            )
        }
    }

    fun updateAmplitude(amplitude: Float) {
        _uiState.update { it.copy(audioAmplitude = amplitude) }
    }

    fun onReadyForSpeech() {
        _uiState.update { it.copy(recordingState = VoiceRecordingState.RECORDING) }
    }

    fun onEndOfSpeech() {
        _uiState.update { it.copy(recordingState = VoiceRecordingState.PROCESSING) }
    }

    fun onStartRecordingInternal() {
        _uiState.update { it.copy(recordingState = VoiceRecordingState.RECORDING) }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    fun clearResult() {
        _uiState.update { it.copy(recognizedText = "") }
    }

    override fun onCleared() {
        super.onCleared()
        amplitudeJob?.cancel()
    }
}
