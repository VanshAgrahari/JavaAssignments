package com.example.myapplication.Day2KotlinAssignment

import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

//Modify your implementation so that fetchUser() and fetchOrders() execute concurrently using async.
//Use:
//async { ... }
//and:
//await()
//Requirement
//The total execution time should be approximately 3 seconds, not 5 seconds.
//Expected concept
//fetchUser()     → 2 seconds
//fetchOrders()   → 3 seconds
//Sequential      → ~5 seconds
//Concurrent      → ~3 seconds

fun main()= runBlocking {

    val defferred1= async {
        fetchUser()
    }

    val defferred2=async{
        fetchOrders()
    }

    val user=defferred1.await()
    val orders=defferred2.await()

    println("id:${user.name} \n name:${user.name}")
    orders.forEach {
        println(it.name)
    }
}
