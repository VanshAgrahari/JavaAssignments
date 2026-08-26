package com.example.myapplication.Day6KotlinAssignment

//## Problem 21 — Lambda
//
//Create:
//
//```kotlin
//val multiply: (Int, Int) -> Int
//val isEven: (Int) -> Boolean
//```
//
//Implement both using lambdas.

val multiply :(Int,Int)->(Int)={a,b->a*b}
val isEven:(Int)->Boolean ={a-> a%2==0}

fun main()
{
    val multiplyresult=multiply(10,20)
    val evenNum= isEven(30)

    println(multiplyresult)
    println(evenNum)
}