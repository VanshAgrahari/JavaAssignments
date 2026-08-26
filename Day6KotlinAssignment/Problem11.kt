package com.example.myapplication.Day6KotlinAssignment
//## Problem 11 — Inheritance

//Create:
//
//```kotlin
//open class Employee(...)
//```
//
//Then:
//
//```kotlin
//class Manager(...) : Employee(...)
//class Developer(...) : Employee(...)
//```
//
//Add and override:
//
//```kotlin
//open fun getRole(): String
//```
open class employeee(val name:String,var sallary:Double)
{
    open fun getRole():String
    {
        return "employee"
    }

}

class Manager(name:String,sallary: Double,val email:String): employeee(name,sallary)
{
    override fun getRole(): String {
        return "Manager"
    }

}

class Developer(name:String,sallary:Double,val email:String) : employeee(name,sallary)
{
    override fun getRole(): String {
        return "Developer"
    }
}

fun main()
{
    val m1 = Manager("Aditya",23000.0,"abc")
    println(m1.getRole())

    val m2= employeee("ankit",25000.0)
    println(m2.sallary)
}

