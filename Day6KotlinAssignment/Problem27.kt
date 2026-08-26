package com.example.myapplication.Day6KotlinAssignment

//## Problem 27 — Number Parsing
//
//Create:
//
//```kotlin
//fun parseSalary(value: String): Double
//```
//
//Handle `NumberFormatException` and return `0.0` for invalid input.

fun parseSalary(value:String): Double{
    try {
        return value.toDouble()
    }
    catch(e: NumberFormatException)
    {
        println("given salary is  not a number")
        return 0.0
    }
}

fun main()
{
    println(parseSalary("1234.7"))
    println(parseSalary("123.4a"))

}