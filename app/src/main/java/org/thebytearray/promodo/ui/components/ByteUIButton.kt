package org.thebytearray.promodo.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class ButtonVariant {
    DEFAULT, SECONDARY, OUTLINE, GHOST, DESTRUCTIVE
}

enum class ButtonSize {
    DEFAULT, SM, LG, ICON
}

@Composable
fun ByteUIButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: ButtonVariant = ButtonVariant.DEFAULT,
    size: ButtonSize = ButtonSize.DEFAULT,
    enabled: Boolean = true,
    content: @Composable () -> Unit
) {
    val colors = when (variant) {
        ButtonVariant.DEFAULT -> ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
        ButtonVariant.SECONDARY -> ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = MaterialTheme.colorScheme.onSecondary,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
        ButtonVariant.DESTRUCTIVE -> ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.error,
            contentColor = MaterialTheme.colorScheme.onError,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
        ButtonVariant.OUTLINE -> ButtonDefaults.outlinedButtonColors(
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onBackground
        )
        ButtonVariant.GHOST -> ButtonDefaults.textButtonColors(
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onBackground
        )
    }

    val height = when (size) {
        ButtonSize.DEFAULT -> 40.dp
        ButtonSize.SM -> 36.dp
        ButtonSize.LG -> 44.dp
        ButtonSize.ICON -> 40.dp
    }

    val padding = when (size) {
        ButtonSize.DEFAULT -> PaddingValues(horizontal = 16.dp, vertical = 8.dp)
        ButtonSize.SM -> PaddingValues(horizontal = 12.dp, vertical = 6.dp)
        ButtonSize.LG -> PaddingValues(horizontal = 32.dp, vertical = 12.dp)
        ButtonSize.ICON -> PaddingValues(8.dp)
    }

    when (variant) {
        ButtonVariant.OUTLINE -> {
            OutlinedButton(
                onClick = onClick,
                modifier = modifier.height(height),
                enabled = enabled,
                colors = colors,
                shape = RoundedCornerShape(6.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                contentPadding = padding
            ) {
                content()
            }
        }
        ButtonVariant.GHOST -> {
            TextButton(
                onClick = onClick,
                modifier = modifier.height(height),
                enabled = enabled,
                colors = colors,
                shape = RoundedCornerShape(6.dp),
                contentPadding = padding
            ) {
                content()
            }
        }
        else -> {
            Button(
                onClick = onClick,
                modifier = modifier.height(height),
                enabled = enabled,
                colors = colors,
                shape = RoundedCornerShape(6.dp),
                contentPadding = padding
            ) {
                content()
            }
        }
    }
}

@Composable
fun ByteUIButton(
    onClick: () -> Unit,
    text: String,
    modifier: Modifier = Modifier,
    variant: ButtonVariant = ButtonVariant.DEFAULT,
    size: ButtonSize = ButtonSize.DEFAULT,
    enabled: Boolean = true
) {
    ByteUIButton(
        onClick = onClick,
        modifier = modifier,
        variant = variant,
        size = size,
        enabled = enabled
    ) {
        Text(
            text = text,
            fontSize = when (size) {
                ButtonSize.SM -> 13.sp
                ButtonSize.DEFAULT -> 14.sp
                ButtonSize.LG -> 16.sp
                ButtonSize.ICON -> 14.sp
            },
            fontWeight = FontWeight.Medium
        )
    }
}
