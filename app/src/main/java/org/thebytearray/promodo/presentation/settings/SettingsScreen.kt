package org.thebytearray.promodo.presentation.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.thebytearray.promodo.ui.components.AlarmSoundSelector
import org.thebytearray.promodo.ui.components.ByteUICard
import org.thebytearray.promodo.ui.components.CardDescription
import org.thebytearray.promodo.ui.components.CardTitle
import org.thebytearray.promodo.ui.components.SliderWithLabel
import org.thebytearray.promodo.ui.components.SwitchWithLabel
import kotlin.math.roundToInt

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = viewModel()
) {
    val settings by viewModel.settings.collectAsState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Header
        Text(
            text = "Settings",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        
        ByteUICard {
            CardTitle(text = "Timer Settings")
            Spacer(modifier = Modifier.height(4.dp))
            CardDescription(text = "Configure your focus and break durations")
            
            Spacer(modifier = Modifier.height(24.dp))
            
            SliderWithLabel(
                value = settings.focusTimeMinutes.toFloat(),
                onValueChange = { viewModel.updateFocusTime(it.roundToInt()) },
                label = "Focus Time",
                valueText = "${settings.focusTimeMinutes} min",
                valueRange = 1f..60f,
                steps = 58
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            SliderWithLabel(
                value = settings.breakTimeMinutes.toFloat(),
                onValueChange = { viewModel.updateBreakTime(it.roundToInt()) },
                label = "Break Time",
                valueText = "${settings.breakTimeMinutes} min",
                valueRange = 1f..30f,
                steps = 28
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        ByteUICard {
            CardTitle(text = "Appearance")
            Spacer(modifier = Modifier.height(4.dp))
            CardDescription(text = "Customize the look and feel")
            
            Spacer(modifier = Modifier.height(24.dp))
            
            SwitchWithLabel(
                checked = settings.isDarkTheme,
                onCheckedChange = { viewModel.updateTheme(it) },
                label = "Dark Theme",
                description = "Use dark color scheme"
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        ByteUICard {
            CardTitle(text = "Notifications")
            Spacer(modifier = Modifier.height(4.dp))
            CardDescription(text = "Configure alert preferences")
            
            Spacer(modifier = Modifier.height(24.dp))
            
            SwitchWithLabel(
                checked = settings.isAlarmEnabled,
                onCheckedChange = { viewModel.updateAlarmEnabled(it) },
                label = "Sound Alarm",
                description = "Play sound when timer completes"
            )
            
            if (settings.isAlarmEnabled) {
                Spacer(modifier = Modifier.height(16.dp))
                
                AlarmSoundSelector(
                    currentSoundUri = settings.alarmSoundUri,
                    onSoundSelected = { viewModel.updateAlarmSoundUri(it) }
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            SwitchWithLabel(
                checked = settings.isVibrateEnabled,
                onCheckedChange = { viewModel.updateVibrateEnabled(it) },
                label = "Vibrate",
                description = "Vibrate when timer completes"
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}

