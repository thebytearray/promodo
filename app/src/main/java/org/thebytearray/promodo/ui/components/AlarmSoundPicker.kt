package org.thebytearray.promodo.ui.components

import android.media.RingtoneManager
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.thebytearray.promodo.domain.model.AlarmSound

@Composable
fun AlarmSoundSelector(
    currentSoundUri: String?,
    onSoundSelected: (String?) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showDialog by remember { mutableStateOf(false) }
    
    val currentSoundName = remember(currentSoundUri) {
        if (currentSoundUri != null) {
            try {
                val uri = android.net.Uri.parse(currentSoundUri)
                val ringtone = RingtoneManager.getRingtone(context, uri)
                ringtone.getTitle(context)
            } catch (e: Exception) {
                "Default"
            }
        } else {
            "Default"
        }
    }
    
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { showDialog = true }
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Alarm Sound",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = currentSoundName,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Icon(
            imageVector = Icons.Default.MusicNote,
            contentDescription = "Select sound",
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
    
    if (showDialog) {
        AlarmSoundDialog(
            currentSoundUri = currentSoundUri,
            onDismiss = { showDialog = false },
            onSoundSelected = { uri ->
                onSoundSelected(uri)
                showDialog = false
            }
        )
    }
}

@Composable
private fun AlarmSoundDialog(
    currentSoundUri: String?,
    onDismiss: () -> Unit,
    onSoundSelected: (String?) -> Unit
) {
    val context = LocalContext.current
    
    val alarmSounds = remember {
        val sounds = mutableListOf<AlarmSound>()
        
        // Add default option
        sounds.add(
            AlarmSound(
                name = "Default (System Notification)",
                uri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
            )
        )
        
        val ringtoneManager = RingtoneManager(context)
        
        // Get all alarm sounds
        try {
            ringtoneManager.setType(RingtoneManager.TYPE_ALARM)
            val alarmCursor = ringtoneManager.cursor
            while (alarmCursor.moveToNext()) {
                val title = alarmCursor.getString(RingtoneManager.TITLE_COLUMN_INDEX)
                val uri = ringtoneManager.getRingtoneUri(alarmCursor.position)
                sounds.add(AlarmSound(name = title, uri = uri))
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        
        // Get notification sounds
        try {
            ringtoneManager.setType(RingtoneManager.TYPE_NOTIFICATION)
            val notifCursor = ringtoneManager.cursor
            while (notifCursor.moveToNext()) {
                val title = notifCursor.getString(RingtoneManager.TITLE_COLUMN_INDEX)
                val uri = ringtoneManager.getRingtoneUri(notifCursor.position)
                // Avoid duplicates
                if (sounds.none { it.uri == uri }) {
                    sounds.add(AlarmSound(name = title, uri = uri))
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        
        // Get some ringtones as additional options
        try {
            ringtoneManager.setType(RingtoneManager.TYPE_RINGTONE)
            val ringtoneCursor = ringtoneManager.cursor
            var count = 0
            while (ringtoneCursor.moveToNext() && count < 10) {
                val title = ringtoneCursor.getString(RingtoneManager.TITLE_COLUMN_INDEX)
                val uri = ringtoneManager.getRingtoneUri(ringtoneCursor.position)
                // Avoid duplicates
                if (sounds.none { it.uri == uri }) {
                    sounds.add(AlarmSound(name = title, uri = uri))
                    count++
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        
        sounds
    }
    
    var selectedUri by remember { mutableStateOf(currentSoundUri) }
    var previewRingtone by remember { mutableStateOf<android.media.Ringtone?>(null) }
    
    AlertDialog(
        onDismissRequest = {
            previewRingtone?.stop()
            onDismiss()
        },
        title = {
            Text(
                text = "Select Alarm Sound",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
        },
        text = {
            LazyColumn {
                items(alarmSounds) { sound ->
                    val isDefaultSound = sound.name.startsWith("Default")
                    val isSelected = if (isDefaultSound) {
                        selectedUri == null || selectedUri == sound.uri.toString()
                    } else {
                        selectedUri == sound.uri.toString()
                    }
                    
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                // Stop previous preview
                                previewRingtone?.stop()
                                
                                // Update selection
                                selectedUri = if (isDefaultSound) null else sound.uri.toString()
                                
                                // Play preview
                                try {
                                    val ringtone = RingtoneManager.getRingtone(context, sound.uri)
                                    ringtone.play()
                                    previewRingtone = ringtone
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                            }
                            .padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = isSelected,
                            onClick = null,
                            colors = RadioButtonDefaults.colors(
                                selectedColor = MaterialTheme.colorScheme.primary
                            )
                        )
                        Text(
                            text = sound.name,
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }
        },
        confirmButton = {
            ByteUIButton(
                onClick = {
                    previewRingtone?.stop()
                    onSoundSelected(selectedUri)
                },
                text = "Confirm",
                variant = ButtonVariant.DEFAULT,
                size = ButtonSize.SM
            )
        },
        dismissButton = {
            ByteUIButton(
                onClick = {
                    previewRingtone?.stop()
                    onDismiss()
                },
                text = "Cancel",
                variant = ButtonVariant.OUTLINE,
                size = ButtonSize.SM
            )
        },
        containerColor = MaterialTheme.colorScheme.surface,
        titleContentColor = MaterialTheme.colorScheme.onSurface,
        textContentColor = MaterialTheme.colorScheme.onSurface
    )
}

