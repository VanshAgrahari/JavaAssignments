package com.example.myapplication.Day6KotlinAssignment

//## Problem 26 — Safe Division
//
//Create:
//
//```kotlin
//fun divide(a: Int, b: Int): Int
//```
//
//Handle division by zero using `try-catch`.

fun divide(a:Int,b:Int): Int
{
    try{
        return a/b
    }
    catch (e: ArithmeticException)
    {
        println("Cant divide by zero")
        return 0;
    }
}

fun main()
{
    println(divide(10,2))
    println(divide(10,0))


}