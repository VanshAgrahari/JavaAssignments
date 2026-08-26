package com.example.myapplication.Day6KotlinAssignment

class Account(val accountNumber:String,var balance:Double,val isActive:Boolean)
{
    fun withdraw(amount:Double)
    {
        check(isActive)
        {
            "Account is not active"
        }
        check(balance>=amount)
        {
            "Balance is less"

        }

        balance-=amount
        println("Withdrawn Successfully")
    }


}

fun main()
{
    val a1=Account("12345",23000.0,true)
    a1.withdraw(1200.0)

    val a2=Account("123456",23000.0,false)
    a2.withdraw(1200.0)
}