package com.example.myapplication.Day6KotlinAssignment
//Create at least 10 employees.
//
//## Problem 12 — Basic List Operations
//
//Perform:
//
//1. Print all employees.
//2. Print first and last employee.
//3. Print employee count.
//4. Check whether employee ID `105` exists.
//5. Print using `forEach`

data class employee
    (val id: Int,
     val name: String,
     val age: Int,
     val salary: Int,
     val department: String,
     val skills: List<String>,
     val isActive: Boolean)


fun main()
{
    val employees = listOf(
        employee(1, "Rahul", 28, 70000, "Android", listOf("Kotlin", "Android"), true),
        employee(2, "Priya", 26, 65000, "Android", listOf("Kotlin", "Jetpack"), true),
        employee(3, "Amit", 32, 90000, "Backend", listOf("Java", "Spring"), true),
        employee(4, "Ravi", 29, 85000, "Backend", listOf("Kotlin", "Spring Boot"), true),
        employee(5, "Neha", 27, 60000, "QA", listOf("Selenium", "Testing"), true),
        employee(6, "Karan", 35, 95000, "Backend", listOf("Java", "Microservices"), false),
        employee(7, "Sneha", 30, 75000, "QA", listOf("Selenium", "Appium"), true),
        employee(8, "Vikas", 31, 80000, "DevOps", listOf("Docker", "AWS"), true),
        employee(9, "Anjali", 25, 70000, "DevOps", listOf("AWS", "Jenkins"), true),
        employee(10, "Rohit", 34, 100000, "Frontend", listOf("React", "JavaScript"), true),
        employee(11, "Pooja", 29, 78000, "Frontend", listOf("React", "TypeScript"), false),
        employee(12, "Arjun", 27, 72000, "Android", listOf("Kotlin", "Compose"), true),
        employee(13, "Meera", 33, 88000, "Frontend", listOf("Angular", "TypeScript"), true),
        employee(14, "Suresh", 36, 110000, "DevOps", listOf("AWS", "Kubernetes"), true),
        employee(15, "Divya", 28, 68000, "QA", listOf("Cypress", "Testing"), true)
    )

    //
//1. Print all employees.
    println(employees)
//2. Print first and last employee.
    println(employees.first())
    println(employees.last())
//3. Print employee count.
    println(employees.count())
//4. Check whether employee ID `105` exists.
    println(employees.any { it.id==105 })
//5. Print using `forEach`
    employees.forEach { println(it) }



}