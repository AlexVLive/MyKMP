package com.example.mykmp

import network.HttpClientConfig
import network.NetworkProvider

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

fun initNetworkProvider(){
    NetworkProvider.init(HttpClientConfig(
        baseUrl = "https://pokeapi.co/api/",
        enableLogging = true,
    ))
}
