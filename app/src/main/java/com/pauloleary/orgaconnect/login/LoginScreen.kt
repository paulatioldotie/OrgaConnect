package com.pauloleary.orgaconnect.login

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.pauloleary.orgaconnect.R
import com.pauloleary.orgaconnect.dialog.LoginAlertDialog
import com.pauloleary.orgaconnect.home.CreateAccountScreen
import com.pauloleary.orgaconnect.ui.theme.OrgaConnectTheme

@Composable
fun LoginScreen(onLoginPressed: (email: String, password: String) -> Unit = { _, _ ->  },
                onForgotPasswordPressed: (email: String, password: String) -> Unit = { _, _ ->  },
                launchCreateAccountScreen: () -> Unit = {},
                showErrorDialog: () -> Unit = {},
                hideErrorDialog: () -> Unit = {},
                state: LoginState) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var showRegistrationCard by remember { mutableStateOf(state.showRegistrationCard) }
    var showForgotPasswordCard by remember { mutableStateOf(state.showForgotPasswordCard) }

    if (state.showErrorDialog){
        LoginAlertDialog(
            showDialog = true,
            dialogTitle = stringResource(R.string.sign_in),
            confirmText = stringResource(R.string.ok),
            message = stringResource(R.string.error_message),
            onDismissRequest = {
                hideErrorDialog()
            }
        )
    }

    OrgaConnectTheme {

        Surface(color = MaterialTheme.colorScheme.background) {

            Box(modifier = Modifier.fillMaxSize()) {

                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(200.dp)
                            .clip(CircleShape)
                    ) {
                        Image(
                            painter = painterResource(R.drawable.orgaconnect_logo),
                            contentDescription = "Company Logo",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.fillMaxSize(0.7f) // Scales the logo to 70% of the circle size
                        )
                    }

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text(stringResource(R.string.email)) },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email
                        ),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text(stringResource(R.string.password)) },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        modifier = Modifier.fillMaxWidth(0.7f).height(50.dp),
                        onClick = {
                            if (email.isNotEmpty() && password.isNotEmpty()) {
                                onLoginPressed(email, password)
                                //AnalyticsManager().logButtonClick("Login Button")
                                hideErrorDialog()
                            } else {
                                showErrorDialog()
                            }
                        }
                    ) {
                        if (state.isLoggingIn) {
                            CircularProgressIndicator(
                                modifier = Modifier
                                    .size(15.dp),
                                strokeWidth = 1.dp,
                                color = Color.White
                            )
                        } else {
                            Text(stringResource(R.string.sign_in).uppercase())
                        }

                    }
                    Spacer(modifier = Modifier.height(20.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                        Text(
                            text = stringResource(R.string.create_an_account),
                            modifier = Modifier.clickable {
                                launchCreateAccountScreen()
                            }
                        )
                        Text(" | ")
                        Text(
                            text = stringResource(R.string.forgot_password),
                            modifier = Modifier.clickable {
                                showForgotPasswordCard = true
                            }
                        )
                    }
                }

                // --- Overlay ---
                AnimatedVisibility(
                    visible = showRegistrationCard,
                    enter = fadeIn(),
                    exit = fadeOut(),
                    label = ""
                ) {
                    // Scrim
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.5f))
                            .clickable(
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            ) { showRegistrationCard = false }, // tap outside to dismiss
                        contentAlignment = Alignment.Center
                    ) {
                        AnimatedVisibility(
                            visible = showRegistrationCard,
                            enter = slideInVertically(initialOffsetY = { it / 2 }) + fadeIn(),
                            exit = slideOutVertically(targetOffsetY = { it / 2 }) + fadeOut(),
                            label = ""
                        ) {

                        }
                    }
                }


                AnimatedVisibility(
                    visible = showForgotPasswordCard,
                    enter = fadeIn(),
                    exit = fadeOut(),
                    label = ""
                ) {
                    // Scrim
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.5f))
                            .clickable(
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            ) { showForgotPasswordCard = false }, // tap outside to dismiss
                        contentAlignment = Alignment.Center
                    ) {
                        AnimatedVisibility(
                            visible = showForgotPasswordCard,
                            enter = slideInVertically(initialOffsetY = { it / 2 }) + fadeIn(),
                            exit = slideOutVertically(targetOffsetY = { it / 2 }) + fadeOut(),
                            label = ""
                        ) {
                            ForgotPasswordCard(
                                onDismiss = { showForgotPasswordCard = false },
                                onForgotPassword = { email, password ->  onForgotPasswordPressed(email, password) }
                            )
                        }
                    }
                }
            }
        }
    }
}