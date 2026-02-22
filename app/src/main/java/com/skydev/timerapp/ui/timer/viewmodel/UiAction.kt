package com.skydev.timerapp.ui.timer.viewmodel

sealed interface UiAction {
    data object Start : UiAction
    data object Stop : UiAction
}