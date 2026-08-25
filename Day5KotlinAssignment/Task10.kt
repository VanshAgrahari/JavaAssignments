package com.example.myapplication.Day5KotlinAssignment

//## Problem 10 — Even Numbers
//
//Given:
//
//```kotlin
//val numbers = (1..50).toList()
//```
//
//Create a list containing only even numbers.
//
//**Requirement:** Use `filter`.

fun main()
{
    val numbers = (1..50).toList()
    val even=numbers.filter { it%2==0 }
    even.forEach { println(it) }
}