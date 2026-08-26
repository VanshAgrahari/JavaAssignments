package com.example.myapplication.Day6KotlinAssignment



fun main()
{
//## Problem 5 — Loops
//
//Print numbers from `1` to `100`.

    println("All numbers")
    for (i in 1..100)
    {
        print("$i ")
    }


//
//Print even numbers, odd numbers, and their totals.
     val even=mutableListOf<Int>()
     val odd=mutableListOf<Int>()

    for(i in 1..100)
    {
        if(i%2==0)
        {
            even.add(i)
        }
        else
        {
            odd.add(i)
        }
    }

    val sume=even.sum()
    val sumo=odd.sum()

    println("even list")
    println(even)
    println("sum of even= $sume")

    println("odd list")
    println(odd)
    println("sum of odd= $sumo")




}