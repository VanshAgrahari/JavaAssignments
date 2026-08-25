package com.example.myapplication.Day5KotlinAssignment

//## Problem 8 — Mutable Collections
//
//Create a mutable list:
//
//```
//Laptop
//Mobile
//Tablet
//Keyboard
//Mouse
//```
//
//Perform:
//
//1. Add `Monitor`.
//2. Remove `Mouse`.
//3. Replace `Tablet` with `Smart Watch`.
//4. Print the final list.

fun main()
{
    val items=mutableListOf<String>("Laptop","Mobile","Tablet","Keyboard","Mouse")
    items.add("Monitor")

    println(items)

    items.remove("Mouse")
    println(items)

    items[items.indexOf("Tablet")]="Smart Watch"


    items.forEach { println(it) }
}