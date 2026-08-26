package com.example.myapplication.Day6KotlinAssignment

//## Problem 7 — Employee Data Class
//
//Create:
//
//```kotlin
data class Employee(
    val id: Int,
    val name: String,
    val age: Int,
    val salary: Double,
    val department: String,
    val isActive: Boolean
)
//```
//
//Create at least 5 employees.


//## Problem 8 — Employee Functions
//
//Create:
//
//```kotlin
fun getAnnualSalary(employee: Employee): Double
{
    return employee.salary*12;
}

fun isSenior(employee: Employee): Boolean
{
    //```
    //
    //An employee is senior if `age >= 30`.
    return employee.age>=30
}

fun main()
{
    val employees = listOf(
        Employee(100, "Aditya", 23, 55000.0, "Android", true),
        Employee(101, "Rahul", 25, 60000.0, "Backend", true),
        Employee(102, "Priya", 24, 58000.0, "Frontend", true),
        Employee(103, "Neha", 27, 70000.0, "HR", false),
        Employee(104, "Arjun", 30, 85000.0, "Android", true)
    )

    println(employees)
}