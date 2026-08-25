package com.example.myapplication.Day5KotlinAssignment

//## Problem 12 — Filter + Map
//
//Given:
//
//```kotlin
//val numbers = listOf(10, 15, 20, 25, 30, 35, 40)
//```
//
//Find numbers that are:
//
//1. Greater than 20
//2. Even
//
//Then multiply them by 2.

fun main()
{
    val numbers = listOf(10, 15, 20, 25, 30, 35, 40)
    val newnumbers=numbers.filter { it>20 && it%2==0 }.map { it*2 }
    println(newnumbers)
}