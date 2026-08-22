package com.example.myapplication.Day4KotlinAssignment.CoroutineExceptionHandler

import kotlinx.coroutines.*

suspend fun fetchData(): String {
    delay(1000)
    throw RuntimeException("Server error")
}

fun main()=runBlocking {
    val handler= CoroutineExceptionHandler{_,exception ->
        println("${exception.message}")
    }
   val job= GlobalScope.launch(handler)
    {
        val data=fetchData()
        println(data)
    }
    println("Main couroutine")
    delay(2000)
}