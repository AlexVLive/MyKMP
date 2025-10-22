package com.example.mykmp.android

import android.app.Application
import com.example.mykmp.initNetworkProvider

class MyApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        println("AAAA manifest")
        initNetworkProvider()
    }
}