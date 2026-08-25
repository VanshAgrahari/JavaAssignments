package com.example.myapplication.Day5KotlinAssignment
//## Problem 5 — Null Safety
//
//Given:
//
//```kotlin
//val email: String? = null
//```
//
//Print:
//
//```
//Email: Not Available
//```
//
//Use safe call `?.` and Elvis operator `?:`.

fun main()
{
    val email:String?=null
    println(email?:"Email :Not Available")

    val printemail=email?.let { it }?:("Email: Not Available")
    print(printemail)
}