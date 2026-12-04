package com.pauloleary.orgaconnect.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.pauloleary.asessors.preferences.PreferencesRepository
import com.pauloleary.asessors.repository.UserRepositoryImpl
import com.pauloleary.asessors.room.User
import com.pauloleary.orgaconnect.hashing.PasswordHasher
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class HomeViewModel : ViewModel(), KoinComponent {

    private val _state = mutableStateOf(HomeState())
    val state: State<HomeState> = _state

    val userRepository: UserRepositoryImpl by inject()

    val prefsRepository: PreferencesRepository by inject()

    @RequiresApi(Build.VERSION_CODES.O)
    fun login(email: String, password: String, navigator: NavHostController) {

        viewModelScope.launch {
            _state.value =
                _state.value.copy(isLoggingIn = true)

            try {
                if (email.isNotEmpty() && password.isNotEmpty()
                    && userRepository.findUser(email) != null){

                    if (PasswordHasher.verifyPassword(password,
                            userRepository.findUser(email)!!.passwordSalt,
                            userRepository.findUser(email)!!.passwordHash)) {

                        navigateToMainScreen(email, navigator)
                    } else {
                        _state.value = _state.value.copy(
                            isLoggingIn = false
                        )
                        showErrorDialog()
                    }

                } else if (email.isNotEmpty() && password.isNotEmpty()
                    && userRepository.findUser(email) == null) {
                    println("Add new User")

                    val salt = PasswordHasher.generateSalt()
                    val hash = PasswordHasher.hashPassword(password, salt)

                    val user = userRepository.addUser(User(username = email, passwordHash = hash, passwordSalt = salt))

                    navigateToMainScreen(email, navigator)
                }

            } catch (e: Exception) {

                println("Error: Exception e: ${e.message}")

                _state.value = _state.value.copy(
                    isLoggingIn = false
                )
            }
        }
    }

    suspend fun navigateToMainScreen(email: String, navigator: NavHostController){

        prefsRepository.saveUserDetails(email)

        _state.value =
            _state.value.copy(
                isLoggingIn = false
            )

        navigator.navigate("main_screen")
    }

    fun launchLearnMore(navController : NavController){
        navController.navigate("learn_more")
    }

    fun launchSignIn(navController : NavController){
        navController.navigate("login")
    }

    fun launchCreateAccount(navController : NavController){
        navController.navigate("create_account")
    }

    fun showErrorDialog(){
        _state.value = _state.value.copy(showErrorDialog = true)
    }
}