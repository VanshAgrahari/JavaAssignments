package com.example.myapplication.Day5KotlinAssignment

//## Problem 14 — `first` vs `firstOrNull`
//
//Using the same employee list:
//
//1. Find the first employee whose salary is greater than `60000`.
//2. Find the first employee whose salary is greater than `200000`.
//
//Use `firstOrNull`.
//
//The second operation should return `null`.
//
//Handle the result safely.

fun main()
{
    val employees = listOf(
        Employee(101, "Rahul", 50000),
        Employee(102, "Amit", 70000),
        Employee(103, "Priya", 60000),
        Employee(104, "Neha", 90000)
    )

    val emp1 =employees.firstOrNull { it.salary>60000 }
    val emp2=employees.firstOrNull{it.salary>200000}

    println("$emp1 \n ${emp2?:"Noone have salary greater than 200000"}")
}