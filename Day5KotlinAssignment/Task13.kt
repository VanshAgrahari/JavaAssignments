package com.example.myapplication.Day5KotlinAssignment

//Create:
//
//```kotlin
data class Employee(
    val id: Int,
    val name: String,
    val salary: Int
)
//```
//
//Given:
//
//```kotlin
//val employees = listOf(
//    Employee(101, "Rahul", 50000),
//    Employee(102, "Amit", 70000),
//    Employee(103, "Priya", 60000),
//    Employee(104, "Neha", 90000)
//)
//```
//
//Find employee ID `103`.

fun main()
{
    val employees = listOf(
        Employee(101, "Rahul", 50000),
        Employee(102, "Amit", 70000),
        Employee(103, "Priya", 60000),
        Employee(104, "Neha", 90000)
    )


    val required=employees.find { it.id==103 }
    println("id:${required?.id} name:${required?.name} salary:${required?.salary}")



}