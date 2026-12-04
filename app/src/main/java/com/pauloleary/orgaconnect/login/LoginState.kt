package com.pauloleary.orgaconnect.login

data class LoginState(
    val isLoggingIn: Boolean = false,
    var showErrorDialog: Boolean = false,
    var showRegistrationCard: Boolean = false,
    var showForgotPasswordCard: Boolean = false
)