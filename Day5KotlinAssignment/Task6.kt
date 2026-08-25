package com.example.myapplication.Day5KotlinAssignment

//## Problem 6 — Student List
//
//Create:
//
//```kotlin
//val students = listOf(
//    "Rahul",
//    "Amit",
//    "Priya",
//    "Neha",
//    "Ravi"
//)
//```
//
//Perform:
//

//2. Print the first student.
//3. Print the last student.
//4. Print the number of students.
//5. Check whether `"Priya"` exists.
//6. Check whether `"Karan"` exists.
//7. Print students using `forEach`.

fun main()
{
    val students = listOf(
        "Rahul",
        "Amit",
        "Priya",
        "Neha",
        "Ravi"
    )
//1. Print all students.
    for(i in students)
    {
        print("$i ")
    }
println()
//2. Print the first student.
    println(students.first())
//3. Print the last student.
    println(students.last())
//4. Print the number of students.
    println(students.size)
//5. Check whether `"Priya"` exists.
    println(students.contains("Priya"))
//6. Check whether `"Karan"` exists.
    println(students.contains("Karan") )
//7. Print students using `forEach`.
    students.forEach { print("$it ") }


}
