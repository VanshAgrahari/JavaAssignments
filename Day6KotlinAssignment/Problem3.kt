package com.example.myapplication.Day6KotlinAssignment

//## Problem 3 — Employee Grade
//
//Create:
//
//```kotlin
//fun getPerformanceGrade(score: Int): String
//```
//
//| Score | Grade |
//| --- | --- |
//| 90–100 | A |
//| 80–89 | B |
//| 70–79 | C |
//| 60–69 | D |
//| < 60 | F |
//
//Handle invalid scores.

fun getPerformanceGrade(marks:Int): String
{
    return when
    {
        marks !in (0..100) -> "Invalid marks"
        marks>=90 ->"A"
        marks>=80 ->"B"
        marks>=70 ->"C"
        marks>=60 ->"D"
        else ->"F"
    }
}

fun main()
{
    val marks: Int
    marks=readln().toInt()
    println(getPerformanceGrade(marks))
}