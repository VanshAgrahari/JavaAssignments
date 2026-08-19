package com.example.myapplication.Day1KotlinAssignemnt

//Section 5 — Higher-Order Functions & Lambdas (20 min)
//

//Given val marks = listOf(45, 67, 89, 32, 91, 58, 76), use:


fun calculate(
    val1:Int,
    val2:Int,
    operation: (Int,Int)->Int
) :Int
{
    return operation(val1,val2);
}

fun main()
{

    //Write a higher-order function calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int. Use it to compute both the sum and the difference of two numbers using two different lambdas passed at the call site.
//
   val add= calculate(100,20,{a,b->a+b});
   val sub= calculate(100,20) {a,b->a-b}
    println(add);
    println(sub)

    //Given val marks = listOf(45, 67, 89, 32, 91, 58, 76), use:
    val marks=listOf(45, 67, 89, 32, 91, 58, 76)

//    marks above 50
    val above50=marks.filter{it>50}
    println(above50)

//    change to percentage
    val percentage=marks.map{"$it%"}
    println(percentage)

    val sum=marks.reduce{a,b->a+b}
    val avg=(sum*1.0/marks.size)
    println(avg)

    val isParsing:(Int)->Boolean={marks->marks>=40}


    val getfilteredmarks=marks.filter{isParsing(it)}
    println(getfilteredmarks)

}