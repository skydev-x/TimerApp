package com.skydev.timerapp.ui.timer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class TimerViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState())
    val uiState = _uiState.asStateFlow()


    var timerJob: Job? = null

    fun onEvent(action: UiAction) {
        when (action) {
            is UiAction.Stop -> {
                stop()
            }

            is UiAction.Start -> {
                start()
            }
        }
    }

    private fun start() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isStopped = false
                )
            }
            while (isActive) {
                _uiState.update {
                    it.copy(
                        timer = _uiState.value.timer + 1
                    )
                }
                delay(1000L)
            }
        }
    }

    private fun stop() {
        timerJob?.cancel()
        _uiState.update {
            UiState()
        }
    }


}