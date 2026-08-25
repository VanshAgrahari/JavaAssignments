package com.example.myapplication.Day5KotlinAssignment

//## Problem 16 — Sorting
//
//Sort employees:
//
//### A. Salary ascending
//
//Use `sortedBy`.
//
//### B. Salary descending
//
//Use `sortedByDescending`.
//
//Expected descending order:
//
//```
//Neha    90000
//Amit    70000
//Priya   60000
//Rahul   50000
//```

fun main()
{
    val employees = listOf(
        Employee(101, "Rahul", 50000),
        Employee(102, "Amit", 70000),
        Employee(103, "Priya", 60000),
        Employee(104, "Neha", 90000)
    )

    val sortedascending=employees.sortedBy { it.salary }
    val sortedbydescending=employees.sortedByDescending { it.salary }

    println(sortedascending)
    println(sortedbydescending)
}