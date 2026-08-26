package com.example.myapplication.Day6KotlinAssignment

//## Problem 10 — Interface
//Create:
//```kotlin
//interface Payable {
//    fun calculatePayment(): Double
//}
//```
//
//Create `FullTimeEmployee` and `ContractEmployee` implementing `Payable`.
//
//- Full-time payment = monthly salary
//- Contract payment = hours worked × hourly rate


interface Payable{
    fun calculatePayment(): Double
}

class FullTimeEmployee (val name:String, var monthlysallary:Double): Payable
{
    override fun calculatePayment(): Double {
       return monthlysallary
    }

}

class ContractEmployee(val name:String,var hourWorked:Int,var hourlyRate:Double): Payable
{
    override fun calculatePayment(): Double {
         return hourlyRate*hourWorked
    }

}

fun main()
{
    val contract1= ContractEmployee("Aditya",12,300.0)
    println(contract1.calculatePayment())
}