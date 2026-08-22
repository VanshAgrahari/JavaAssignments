package com.example.myapplication.Day2KotlinAssignment

//Modify fetchOrders() so that it can simulate a failure:
//suspend fun fetchOrders(): List<Order> {
//    delay(3000)
//    throw RuntimeException("Unable to fetch orders")
//}
//Handle the exception properly.
//The application should print:
//User: John
//Failed to load orders:
//Unable to fetch orders

import kotlinx.coroutines.*
suspend fun TakeOrders(): List<Orders> {
    delay(3000)

    throw RuntimeException("Unable to fetch orders")
}


fun main() = runBlocking {

    supervisorScope {
        val Deferred1 = async {
            fetchUser()
        }
        val Deferred2 = async {
            TakeOrders()
        }
        val user = Deferred1.await()

        println("User: ${user.name}")

        try {
            val orders = Deferred2.await()
            for (order in orders) {
                println(order.name)
            }

        } catch (e: Exception) {
            println("Failed to load orders:")
            println(e.message)
        }

    }

}