package com.example.myapplication.Day4KotlinAssignment.flowoperators

import kotlinx.coroutines.flow.*
import kotlinx.coroutines.*

fun main()=runBlocking {
    val data=flow {
        for(i in 1..10)
        {
            emit(i)
            delay(1000)
        }
    }
    data.filter { it%2==0 }.map{it*10}.onEach { it }.collect { it->println(it) }
}
