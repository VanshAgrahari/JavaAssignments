package com.example.myapplication.Day6KotlinAssignment


//## Problem 33 — Exception Propagation
//
//Create:
//
//```
//functionA()
//↓
//functionB()
//↓
//functionC()
//```
//
//Make `functionC()` throw a custom exception. Do not handle it there. Handle it in `functionA()` and demonstrate propagation.


class CustomException(message:String): Exception(message)

fun functionA()
{
    try {
        println("Inside function A")
        functionB()
    }
    catch (e:Exception)
    {

        println("Inside A Exception handled")
        println(e.message)
    }
}

fun functionB()
{
    println("Insode function B")
    functionC()
}

fun functionC()
{
    println("Inside function C")
    throw CustomException("Inside C throws exception")

}

fun main()
{
    functionA()
}






