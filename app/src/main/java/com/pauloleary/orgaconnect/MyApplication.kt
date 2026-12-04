package com.pauloleary.orgaconnect

import android.app.Application
import android.os.Build
import androidx.annotation.RequiresApi
import com.pauloleary.orgaconnect.database.Database
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class MyApplication : Application() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@MyApplication)
            modules(
                getAppModules()
            )
        }

        //Create Room database
        Database().createDb(this@MyApplication)

//        //Populate database tables
//        CoroutineScope(Dispatchers.IO).launch {
//            getKoinScope().get<DatabaseSeederCustomers>().seed()
//        }
//
//        CoroutineScope(Dispatchers.IO).launch {
//            getKoinScope().get<DatabaseSeederProducts>().seed()
//        }
//
//        CoroutineScope(Dispatchers.IO).launch {
//            getKoinScope().get<DatabaseSeederCategories>().seed()
//        }
    }
}
