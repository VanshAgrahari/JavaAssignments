package com.example.myapplication.Day6KotlinAssignment

//## Problem 4 — `when`
//
//Create:
//
//```kotlin
//fun getDepartmentName(code: Int): String
//```
//
//Use:
//
//```
//1 → Android
//2 → Backend
//3 → QA
//4 → DevOps
//5 → iOS
//```
//
//For any other value return `Unknown Department`.

fun getDepartmentName(code:Int): String{
    return when(code)
    {
        1-> "Android"
        2->"Backend"
        3-> "QA"
        4->"DevOps"
        5->"iOS"
        else->"Unknown Department"
    }
}

fun main()
{
    println(getDepartmentName(3))
}