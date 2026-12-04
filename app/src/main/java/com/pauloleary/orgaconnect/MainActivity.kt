package com.pauloleary.orgaconnect

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.pauloleary.orgaconnect.dashboard.MainScreen
import com.pauloleary.orgaconnect.home.CreateAccountRoot
import com.pauloleary.orgaconnect.home.HomeScreenRoot
import com.pauloleary.orgaconnect.login.LoginScreen
import com.pauloleary.orgaconnect.login.LoginState
import com.pauloleary.orgaconnect.ui.theme.OrgaConnectTheme
import com.pauloleary.orgaconnect.welcome.LearnMoreScreenRoot

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OrgaConnectTheme {
                val navController = rememberNavController()
                val state = LoginState()


                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        HomeScreenRoot(navController)
                    }
                    composable("create_account") {
                        CreateAccountRoot(navController)
                    }
                    composable("learn_more") {
                        LearnMoreScreenRoot(navController)
                    }
                    composable("login") {
                        LoginScreen(
                            launchCreateAccountScreen = {navController.navigate("create_account")},
                            state = state
                        )
                    }
                    composable("main_screen") {
                        MainScreen()
                    }
                }
            }
        }
    }
}