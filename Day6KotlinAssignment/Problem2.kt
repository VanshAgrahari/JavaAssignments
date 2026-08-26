package com.example.myapplication.Day6KotlinAssignment

//## Problem 2 — Salary Calculator
//
//Create:
//
//```kotlin
fun calculateAnnualSalary(monthlySalary: Double)
{
    println("annual sallary = ${monthlySalary*12}")
    println("Annual Sallary with hike =${monthlySalary*12 + (monthlySalary*12*10)/100}")

}

fun main()
{
    calculateAnnualSalary(12000.0)
}

//Calculate annual salary and annual salary + 10% bonus.
