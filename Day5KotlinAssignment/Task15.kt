package com.example.myapplication.Day5KotlinAssignment

//Using the employee list:
//
//1. Does any employee earn more than ₹80,000?
//2. Do all employees earn more than ₹40,000?
//3. How many employees earn more than ₹60,000?
//
//Use:
//
//- `any`
//- `all`
//- `count`


fun main() {
    val employees = listOf(
        Employee(101, "Rahul", 50000),
        Employee(102, "Amit", 70000),
        Employee(103, "Priya", 60000),
        Employee(104, "Neha", 90000)
    )


//1. Does any employee earn more than ₹80,000?
    println(employees.any { it.salary>80000 })
//2. Do all employees earn more than ₹40,000?
    println(employees.all { it.salary>40000 })
//3. How many employees earn more than ₹60,000?
    println(employees.count{it.salary>60000})


}