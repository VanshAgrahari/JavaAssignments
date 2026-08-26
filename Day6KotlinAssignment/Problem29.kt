package com.example.myapplication.Day6KotlinAssignment

//## Problem 29 — `require()`
//
//Create:
//
//```kotlin
//fun createEmployee(
//    name: String,
//    age: Int,
//    salary: Double
//)
//```
//
//Validate:
//
//- Name is not blank
//- Age >= 18
//- Salary > 0
//
//Use `require()`.
//note: require gives illegal argument exception

fun createEmployee(name:String,age:Int,salary:Double)
{
    require(name.isNotEmpty())
    {
        "Name cant be blank"
    }

    require(age>=18)
    {
        "You are minor"
    }

    require(salary>0)
    {
        "Not valid salary"
    }

    println("$name $age $salary")

}

fun main()
{
//    createEmployee("Aditya",12,23000.0)
//    createEmployee("Aditya",27,23900.0)
    createEmployee("",11,0.0)
}