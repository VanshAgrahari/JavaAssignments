package com.example.myapplication.Day6KotlinAssignment

//## Problem 6 — Null Safety
//
//Given:
//
//```kotlin
//val email: String? = null
//```
//
//Print `Email: Not Available`.
//
//Use `?.` and `?:`.
//
//Then safely print the length of:
//
//```kotlin
//val phone: String? = "9876543210"
//```

fun main()
{
    val email:String? = null
    println(email?:"Not Available")
    email?.let { println(email) }

    val phone: String? = "9876543210"
    phone?.let {
        println(it)
    }

}