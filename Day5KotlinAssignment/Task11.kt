package com.example.myapplication.Day5KotlinAssignment

//## Problem 11 — Square Numbers
//
//Given:
//
//```kotlin
//val numbers = listOf(1, 2, 3, 4, 5)
//```
//
//Create:
//
//```
//[1, 4, 9, 16, 25]
//```

fun main()
{
    val numbers=listOf(1,2,3,4,5)
    val squares=numbers.map { it*it }
    println(squares)
}