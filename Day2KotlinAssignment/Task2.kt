package com.example.myapplication.Day2KotlinAssignment

//Task 2 — Fetch User and Orders
//
//Inside a coroutine, call:
//fetchUser()
//fetchOrders()
//Print the results in the following format:
//User: John
//User ID: 101
//Orders:
//Laptop
//Headphones
//Keyboard
//Both functions are suspend functions and must be called from a coroutine.

import kotlinx.coroutines.*
data class User(val id:Int,val name:String)
data class Orders(val id:Int,val name:String)

suspend fun fetchUser():User
{
    delay(2000)
    return User(101,"John")
}
suspend fun fetchOrders():List<Orders> {
    delay(3000)
    val arr = listOf(Orders(1, "Laptop"), Orders(2, "HeadPhones"), Orders(3, "Keyboard"))
    return arr;


}

fun main()=runBlocking {
     val user=fetchUser()
     println("id:${user.id}\n Name:${user.name}")
     val orders=fetchOrders()
     orders.forEach {
         it->println(it.name)
     }

}

