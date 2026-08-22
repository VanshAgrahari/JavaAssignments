package com.example.myapplication.Day4KotlinAssignment.ExceptionHandling


//# Problem 6 — Exception Handling
//
//**10 Marks | 10 minutes**
//
//Create:
//
//```kotlin
//suspend fun fetchData(): String {
//    delay(1000)
//    throw RuntimeException("Server error")
//}
//```
//
//Call this function from a coroutine.
//
//Handle the exception properly.
//
//Then implement the same scenario using:
//
//```kotlin
//CoroutineExceptionHandler
//```
//

import kotlinx.coroutines.*

suspend fun fetchData(): String {
    delay(1000)
    throw RuntimeException("Server error")
}

fun main()=runBlocking {
    try {
        val value=fetchData()
        println(value)
    }
    catch (e:Exception)
    {
       println( e.message)
    }
}