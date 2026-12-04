package com.pauloleary.orgaconnect.home

data class HomeState(
    var showSignInCard: Boolean = false,
    var showCreateAccountCard: Boolean = false,
    var showErrorDialog : Boolean = false,
    var isLoggingIn : Boolean = false
)