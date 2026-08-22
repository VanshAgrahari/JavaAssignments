package com.example.myapplication.Day2KotlinAssignment

//Task 4 — Use Dispatchers
//
//Modify the implementation to use appropriate dispatchers.
//Requirements:
//User/order fetching → Dispatchers.IO
//Result processing → appropriate coroutine context
//Do not perform blocking operations on Dispatchers.Main.
//Use:
//withContext(...)
//where appropriate.
//Print the current thread while executing the operations:
//println("Fetching user on: ${Thread.currentThread().name}")
//and:
//println("Fetching orders on: ${Thread.currentThread().name}")

import kotlinx.coroutines.*

fun main()=runBlocking {

    val deferred1=async(Dispatchers.IO) {
        println("calling fetchUser IO ${Thread.currentThread().name}")
        fetchUser()
    }

    val deferred2=async(Dispatchers.IO) {
        println("calling fetch orders IO ${Thread.currentThread().name}")
        fetchOrders()
    }

    val user=deferred1.await()
    val orders=deferred2.await()

    withContext(Dispatchers.Default)
    {
        println("doing operations Default ${Thread.currentThread().name}")

        println("name:${user.name} and id:${user.id}")

        orders.forEach {
            println(it)
        }
    }

}