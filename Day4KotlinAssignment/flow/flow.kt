package com.example.myapplication.Day4KotlinAssignment.flow

import kotlinx.coroutines.flow.*
import kotlinx.coroutines.*

fun main()=runBlocking {

    val data=flow {
        emit(1)
        delay(500)
        emit(2)
        delay(500)
        emit(3)
        delay(500)
        emit(4)
        delay(500)
        emit(5)
        delay(500)

    }

    data.collect {
        it->println("Received:$it")
    }
}

//1. What is Flow?  flow is a concept in which a coroutine can emits large amount of data and it can be collected by any other coroutine
//2. Is Flow cold or hot by default?   flow is cold b/c if noone is collecting data then flow will not execute
//3. What happens when `collect()` is not called?     flow will not execute
//4. What is the difference between `emit()` and `return`?  emit() is used to give any data outside  of coroutine inside flow and return
// is used for a function which can only return 1 value