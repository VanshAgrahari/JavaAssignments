package com.example.myapplication.Day1KotlinAssignemnt

//Section 1 — Data Types & Variables (15 min)
//
//Declare a val for your name (String), your age (Int), your height in meters (Double), and whether you're a
// student (Boolean). Print all four using a single string template in one println() statement.
//

//
//Write a small snippet that takes two Int variables and swaps their values without using
// a third variable (hint: think about what Kotlin offers, or use simple arithmetic/destructuring).

fun main()
{
    val name:String;
    val age:Int;
    val height:Double;
    val isStudent:Boolean;

    println("enter your name,age,height,isStudent respectively");
    name=readln();
    age=readln().toInt()
    height=readln().toDouble()
    isStudent=readln().toBoolean();


    println("name is $name , age is $age, height is $height, isStudent is $isStudent");


    //Predict, then verify: what happens if you try to reassign a val? Write the code, try to break it,
// and add a comment explaining the compiler error.

//    val values are immutable .they cant be reassign

    var val1:Int=5;
    var val2:Int=10

    val1=val1+val2;
    val2=val1-val2;
    val1=val1-val2;

    println("val1 is $val1 and val2 is $val2")



}

