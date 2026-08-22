package com.example.myapplication.Day2KotlinAssignment

//Create a coroutine that performs a long-running operation:
//Processing item 1
//Processing item 2
//Processing item 3
//...
//Processing item 10
//Each item should take 500 ms.
//Cancel the coroutine after approximately 2 seconds.
//Expected output should be similar to:
//Processing item 1
//Processing item 2
//Processing item 3
//Processing item 4
//Coroutine cancelled
//The exact number of processed items may vary slightly.
//Use coroutine cancellation rather than a custom boolean flag.

import kotlinx.coroutines.*
suspend fun processing()
{
    for(i in 1..10)
    {
        println("Processing item $i")
        delay(500)
    }
}

fun main()=runBlocking {

    val job=launch {
        processing()
    }

    delay(2000)
    job.cancel()
}