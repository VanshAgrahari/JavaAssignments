package com.example.myapplication.Day5KotlinAssignment

//## Problem 9 — Product Price Map
//
//Create:
//
//```kotlin
//val products = mapOf(
//    "Laptop" to 80000,
//    "Mobile" to 50000,
//    "Tablet" to 30000,
//    "Mouse" to 1500
//)
//```
//
//Perform:
//
//1. Find the price of `Laptop`.
//2. Check whether `Keyboard` exists.
//3. Print all product names.
//4. Print all prices.
//5. Print product + price together.

fun main()
{
    val products = mapOf(
        "Laptop" to 80000,
        "Mobile" to 50000,
        "Tablet" to 30000,
        "Mouse" to 1500
    )

//1. Find the price of `Laptop`.
    println(products["Laptop"])
//2. Check whether `Keyboard` exists.
    println(products.contains("Keyboard"))
//3. Print all product names.
    println(products.keys)
//4. Print all prices.
    println(products.values)
//5. Print product + price together.
    for((prod,price) in products)
    {
        println("$prod: $price")

    }
}