package com.example.myapplication.Day6KotlinAssignment

class InsufficientBalanceException(message:String): Exception(message)

class AccountB(val accountNumber:String,var balance:Double,val isActive:Boolean)
{
    fun withdraw(amount:Double)
    {
       if(amount>balance)
           throw InsufficientBalanceException("Balance is low")

        balance-=amount
        println("Withdrawn Successfully")
    }


}

fun main()
{
    val a= AccountB("12345",7002.0,true)
    try {
        a.withdraw(20006.0)
    }
    catch (e: InsufficientBalanceException)
    {
        print(e.message)
    }

}