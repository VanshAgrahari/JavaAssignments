package com.example.myapplication.Day6KotlinAssignment

import com.example.myapplication.KotlinDay1.add

//
//```kotlin
//fun calculate(
//    a: Int,
//    b: Int,
//    operation: (Int, Int) -> Int
//): Int
//```
//
//Use it for addition, subtraction, multiplication and division.

fun calculate(a:Int,b:Int,operation:(Int,Int)->Int):Int
{
    return operation(a,b)

}

fun main()
{
    val addition=calculate(100,120,){ a,b->a+b}
    val subtraction=calculate(120,30,){a,b->a-b}
    val multiplication=calculate(12,34,){a,b->a*b}
    val division =calculate(24,6,){a,b ->a/b}

    println("addition ${addition} \n subtraction ${subtraction} \n multiplication ${multiplication} \n division ${division}")
}