package com.example.myapplication.Day4KotlinAssignment.Dispatcher

//Create three coroutines using:
//
//```kotlin
//Dispatchers.IO
//Dispatchers.Default
//Dispatchers.Main
//```
//
//Print the current thread name from each coroutine.
//
//Example:
//
//```
//IO       → DefaultDispatcher-worker-1
//Default  → DefaultDispatcher-worker-2
//Main     → main
//```
//
//### Questions
//
//Explain when you would use:
//
//- `Dispatchers.Main`  :-    whan we want to do ui related task. like change text . we cant put heavy task on it
//- `Dispatchers.IO`:-        when we want to perform read or write operation
//- `Dispatchers.Default`     is used for cpu intensive task like image processing
//
//Also explain why the following is incorrect:
//
//```kotlin
//GlobalScope.launch {                       because in global scope  coroutine will not destroyed even if activity is destroyed
//    // application work
//}
//```
import kotlinx.coroutines.*

fun main(): Unit = runBlocking {
    launch(Dispatchers.IO)
    {
        println("IO ${Thread.currentThread().name}" )

    }
    launch(Dispatchers.Default)
    {
        println("Default: ${Thread.currentThread().name}")
    }
    launch(Dispatchers.Main)
    {
        println("Main ${Thread.currentThread().name}")
    }
}