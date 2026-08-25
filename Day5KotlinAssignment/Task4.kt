package com.example.myapplication.Day5KotlinAssignment
//
//## Problem 4 — FizzBuzz
//
//Write a Kotlin program from `1` to `50`.
//
//Rules:
//
//- Divisible by 3 → `Fizz`
//- Divisible by 5 → `Buzz`
//- Divisible by both → `FizzBuzz`
//- Otherwise → number

fun fizzBuzz(num:Int):String
{
   return when
    {
        num%3==0 && num%5==0 -> "FizzBuzz"
        num%3==0 ->"Fizz"
        num%5==0 ->"Buzz"
        else ->"number"

    }
}

fun main()
{
    for(i in 1..50)
    {
        println("$i: ${fizzBuzz(i)}")
    }
}