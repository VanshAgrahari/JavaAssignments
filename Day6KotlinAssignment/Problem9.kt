package com.example.myapplication.Day6KotlinAssignment

//## Problem 9 — Encapsulation
//
//Create:
//
//```kotlin
//class BankAccount(
//    val accountNumber: String,
//    private var balance: Double
//)
//```
//
//Implement:
//
//```kotlin
//deposit(amount: Double)
//withdraw(amount: Double)
//getBalance()
//```
//
//Validate deposits and withdrawals.

sealed class Result {
    data class Success(val message: String) : Result()
    data class Error(val message: String) : Result()
}

fun printMsg(msg:Result)
{
    when (msg)
    {
        is Result.Success ->println("Success ${msg.message}")
        is Result.Error-> println("Failure ${msg.message}")
    }
}

class BankAccount(val accountNumber: String,private var balance: Double)
{
    fun deposit(amount: Double): Result
    {
        balance+=amount
        println("balance is $balance")
        return (Result.Success("Amount deposited successfully"))
    }
    fun withdraw(amount:Double): Result
    {
        if(amount<=balance)
        {
            //give message of success
            balance-=amount
            println("balance is $balance")
            return (Result.Success("Withdrawn successfully"))
        }
        else
        {
            //give msg of errror
            println("balance is $balance")
            return Result.Error("Less Balance")
        }
    }
}

fun main()
{
    val newAccount= BankAccount("123456",2340.0)
    printMsg(newAccount.withdraw(123.0))
    

}