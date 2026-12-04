package com.pauloleary.orgaconnect

import android.os.Build
import androidx.annotation.RequiresApi
import com.pauloleary.orgaconnect.home.HomeViewModel
import com.pauloleary.orgaconnect.login.LoginViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

@RequiresApi(Build.VERSION_CODES.O)
val appModule = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::LoginViewModel)
}