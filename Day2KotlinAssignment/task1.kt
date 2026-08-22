package com.example.myapplication.Day2KotlinAssignment

import kotlinx.coroutines.*

//Task 1 — Create a Coroutine
//
//Create a main() function and launch a coroutine.
//The coroutine should print:
//Starting dashboard...
//Wait for 1 second using delay() and then print:
//Dashboard started
//You should not use Thread.sleep().

fun main()=runBlocking {
    val job=launch {

        println("Starting Dashboard")
        delay(1000)
        println("Dashboard started")
    }
    job.join()
}

