package com.example.mykmp

import api.ExampleApiImpl
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import utils.onError
import utils.onSuccess

class MyTestRepository{

    private val api = ExampleApiImpl()

    fun getPokemon(){
        GlobalScope.launch(Dispatchers.IO) {
            println("AAAA here")
            api.getPokemon()
                .onSuccess {
                    println("AAAA Success = " + it)
                }
                .onError {
                    println("AAAA Error = " + it)
                }

        }
    }}