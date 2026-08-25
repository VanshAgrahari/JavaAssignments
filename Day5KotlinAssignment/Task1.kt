package com.example.myapplication.Day5KotlinAssignment

//## Problem 1 — Employee Information
//
//Create variables for:
//
//- Employee name
//- Employee ID
//- Age
//- Salary
//- Is employee active?
//
//Print:
//Employee: Rahul
//ID: 101
//Age: 25
//Salary: 55000
//Active: true
//```
//
//### Requirements
//
//Use:
//
//- `val`
//- Appropriate data types
//- String templates

fun main()
{
    val name:String="Rahul"
    val id:Int=101
    val age:Int=25
    val sallary:Double=55000.0
    val isEmployeeActive:Boolean=true

    println("employee:$name \nid:$id\nage:$age\nsallary:$sallary\nisEmployeeActive:$isEmployeeActive")

}