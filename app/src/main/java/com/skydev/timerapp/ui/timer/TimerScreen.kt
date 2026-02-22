package com.skydev.timerapp.ui.timer

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.skydev.timerapp.ui.timer.viewmodel.UiAction
import com.skydev.timerapp.ui.timer.viewmodel.UiState


@Composable
fun TimerScreen(
    modifier: Modifier = Modifier,
    uiState: UiState,
    action : (UiAction) -> Unit,
    onTimerStart : () -> Unit,
) {
    val timer by remember(uiState.timer) {
        derivedStateOf {
            uiState.timer.toString()
        }
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(timer)
        Spacer(Modifier.height(16.dp))
        Row {
            ActionButton(modifier = Modifier.weight(1f), "START") {
                onTimerStart()
                action(UiAction.Start)
            }
            ActionButton(modifier = Modifier.weight(1f), "STOP") {
                action(UiAction.Stop)
            }
        }
    }


}

@Composable
fun ActionButton(
    modifier: Modifier = Modifier,
    label: String,
    action: () -> Unit = {}
) {
    Button(
        modifier = modifier.testTag("action_button"),
        onClick = action
    ) {
        Text(
            text = label
        )
    }
}

