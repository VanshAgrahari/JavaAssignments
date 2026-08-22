package com.example.myapplication.Day4KotlinAssignment.Suspend

//# Problem 2 — `suspend` Function
//
//**10 Marks | 10 minutes**
//
//Create the following function:
//
//```kotlin
//suspend fun fetchUserName(): String
//```
//
//The function should:
//
//- Wait for 2 seconds using `delay()`.
//- Return `"Shiv"`.
//
//Call this function from a coroutine.
//
//Then create:
//
//```kotlin
//fun fetchUserName(): String
//```
//
//and explain why `delay()` cannot directly be used inside the second function.
//### Questions


import kotlinx.coroutines.*
suspend fun fetchUserName(): String{
    delay(2000)
    return "Shiv"
}

fun main()=runBlocking {
    println("calling func")
    val name=fetchUserName()
    println("got reult name:$name")
}

//1. What does the `suspend` keyword mean?
//       susoend keyword is used for a function which will make coroutine wait for some time/suspend coroutine for some time and
//       after that heavy work gets complted then again coroutine comes
//2. Does a `suspend` function automatically run on another thread?
//       no
//3. Can a `suspend` function call another `suspend` function?
//       yes