package com.example.myapplication.Day5KotlinAssignment

//## Problem 2 — Salary Calculator
//
//Create:
//
//```kotlin
//fun calculateAnnualSalary(monthlySalary: Double): Double
//```
//
//Calculate annual salary.
//
//Example:
//
//```
//Input: 50000
//Output: 600000
//```

fun calculateAnnualSalary(monthlySalary: Double): Double
{
    return monthlySalary*12;

}

fun main()
{
    val salary:Double;
    salary=readln().toDouble()
    println("Annual Salary: ${calculateAnnualSalary(salary)}")
}