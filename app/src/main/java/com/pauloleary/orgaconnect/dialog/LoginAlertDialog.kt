package com.pauloleary.orgaconnect.dialog

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign

@Composable
fun LoginAlertDialog(
    showDialog: Boolean,
    onDismissRequest: () -> Unit,
    dialogTitle: String,
    confirmText: String? = null,
    message: String
) {
    if (showDialog) {

        AlertDialog(
            onDismissRequest = onDismissRequest,
            title = {
                Text(text = dialogTitle,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center)
            },
            text = {
                Text(text = message, color = MaterialTheme.colorScheme.primary)
            },
            confirmButton = {
                TextButton(
                    onClick = { onDismissRequest() }
                ) {
                    confirmText?.let {
                        Text(it, color = MaterialTheme.colorScheme.primary)
                    }
                }
            },
            containerColor = Color.White
        )
    }
}