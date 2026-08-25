package com.example.myapplication.Day5KotlinAssignment

//# 🟣 PART 6 — Kotlin Collection Challenge
//
//**Estimated time: 20 minutes**
//
//Given:
//
//```kotlin
//val transactions = listOf(
//    1200,
//    -500,
//    3000,
//    -200,
//    1500,
//    -700,
//    5000,
//    -1000
//)
//```
//
//Where:
//
//- Positive → Income
//- Negative → Expense
//
//Find:
//
//1. Total income
//2. Total expense
//3. Highest income
//4. Highest expense
//5. Number of expenses
//6. List containing only positive transactions
//7. List containing only negative transactions
//8. Final balance
//
//Try to solve these using collection operations instead of traditional loops.

fun main()
{
        val transactions = listOf(
        1200,
        -500,
        3000,
        -200,
        1500,
        -700,
        5000,
        -1000
    )

//1. Total income
    println("Total income is ${transactions.filter { it>0 }.sum()}")
//2. Total expense
    println("Total expense is ${transactions.filter { it<0 }.sum()*-1}")
//3. Highest income
    println("Highest Income is ${transactions.max()}")
//4. Highest expense
    println("Highest Expense is ${transactions.min()*-1}")
//5. Number of expenses
    println("Number of Expense is ${transactions.count { it<0 }}")
//6. List containing only positive transactions
    println("Positive transactions are ${transactions.filter { it>0 }}")
//7. List containing only negative transactions
    println("Negative transactions are ${transactions.filter { it<0 }}")
//8. Final balance
    println("Final Balance is ${transactions.sum()}")



}