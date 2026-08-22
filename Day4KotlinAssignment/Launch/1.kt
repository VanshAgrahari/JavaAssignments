package com.example.myapplication.Day4KotlinAssignment.Launch

import kotlinx.coroutines.*


//Write a Kotlin program that:
//
//1. Prints `"Main Started"`.
//2. Starts a coroutine using `launch`.
//3. Inside the coroutine, prints numbers `1` to `5`.
//4. Adds a `500ms` delay between each number.
//5. Prints `"Main Finished"`.
//
//Expected output should look similar to:`
//Main Started
//1
//2
//3
//4
//5
//Main Finished
//```
//
//### Questions
//



fun main()=runBlocking{    // runblocking is like a coroutine scope
    println("Main started" )  //runblock coroutine will print main started
    launch{                       // launch starts new coroutine but dont stop runblocking coroutine
        for(i in 1..5)
        {
            println(i)              // due to delay of 500ms launch coroutine wait /suspend for 500ms while runblocking coroutine'
                                   // will keep executing  so it will print main finished first before printing all numbers
            delay(500)
        }
    }

    println("Main finished")
}


//1. What is the purpose of `launch()`?
        // launch is basically ised to create new coroutine
//2. Why is `delay()` different from `Thread.sleep()`?
      //  delay() is used to suspend that coroutine or wait. while thread.sleep blocks the thread. but during that delay
//  the thread can also launch another coroutine

//3. Does `launch()` create a new thread?
// no launch create a new coroutine

