package com.example.myapplication.Day5KotlinAssignment

//Given:
//
//```kotlin
//val numbers = listOf(
//    10, 20, 30, 20, 40, 10, 50, 30
//)
//```
//
//Create a collection containing only unique numbers.
//
//Expected:
//
//```
//[10, 20, 30, 40, 50]
//```
//
//Use a `Set`, then convert the result back to a `List`.

fun main()
{
    val numbers = listOf(
    10, 20, 30, 20, 40, 10, 50, 30)

    val uniqueNumbers=numbers.toSet().toList()
    println(uniqueNumbers)
}