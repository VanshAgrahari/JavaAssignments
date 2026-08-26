package com.example.myapplication.Day6KotlinAssignment

fun parseSallary(salary:String): Double=

    try {
        salary.toDouble()
    } catch (e: NumberFormatException) {
        println("salary is not numeric")
        0.0
    }

fun main()
{
    println(parseSallary("1234.7"))
    println(parseSallary("123.abc"))
}


