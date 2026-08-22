package com.example.myapplication.Day2KotlinAssignment

import kotlinx.coroutines.*

fun main() = runBlocking {

    println("Application Started")
    println("Fetching dashboard...")
    val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    val dashboardJob = scope.launch {
        try {
            val Deferred1 = async {
                fetchUser()
            }
            val Deferred2 = async {
                fetchOrders()
            }
            val user = Deferred1.await()
            val orders = Deferred2.await()

            withContext(Dispatchers.Default) {

                println("User: ${user.name}")
                println("User ID: ${user.id}")
                println("Orders:")

                for (order in orders) {
                    println(order.name)
                }
                println("Dashboard loaded successfully")
            }

        } catch (e: Exception) {
            println("Failed to load dashboard: ${e.message}")
        }
    }

    dashboardJob.join()
    delay(2000)
    scope.cancel()
}