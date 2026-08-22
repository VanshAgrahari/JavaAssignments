package com.example.myapplication.Day4KotlinAssignment.Cancellationjob
//# Problem 5 — Coroutine Cancellation
//
//**10 Marks | 10 minutes**
//
//Create a coroutine that simulates downloading a file.
//
//Print:
//
//```
//Downloading 10%
//Downloading 20%
//Downloading 30%
//...
//Downloading 100%
//```
//
//Add a `500ms` delay between each step.
//
//After **2 seconds**, cancel the coroutine.
//
//Use:
//
//```kotlin
//job.cancel()
//job.join()
//```
//
//Expected behavior:
//
//```
//Downloading 10%
//Downloading 20%
//Downloading 30%
//Downloading 40%
//
//Download cancelled
//```
//
//### Questions
//
//1. What does `cancel()` do?      cancel put request to cancel that coroutine
//2. What does `join()` do?        join() waits for that coroutine to work first then proceed
//3. Is coroutine cancellation cooperative?        yes the things like delay() isActive() all are coroutine cancellation cooperative
//4. Why does `delay()` respond to cancellation?        so that coroutine can detect whether there is a canecel request for that coroutine


import kotlinx.coroutines.*
fun main()=runBlocking {
    var job =launch {
        for(currentprogress in 10..100 step 10)
        {
            println("Downloading $currentprogress")
                delay(500)
        }

        println("Download has been completed")
    }

    delay(2000)
    job.cancel()
    job.join()

    println("download has been cancelled")
}


