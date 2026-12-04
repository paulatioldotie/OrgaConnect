package com.pauloleary.orgaconnect


import android.os.Build
import androidx.annotation.RequiresApi
import org.koin.core.module.Module

@RequiresApi(Build.VERSION_CODES.O)
fun getAppModules(): List<Module> = listOf(
    // App-level
    appModule,
    dataModule
)