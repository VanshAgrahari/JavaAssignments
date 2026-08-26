package com.example.myapplication.Day6KotlinAssignment

fun division( dividend:String, divisor:String):Double
{
    try
    {
        return dividend.toDouble()/divisor.toDouble()
    }
    catch (e: NumberFormatException)
    {
        println("Number format exception")
        return 0.0
    }
    catch (e: ArithmeticException)
    {
        println("Arithmetic Exception")
        return 0.0
    }
    catch (e: Exception)
    {
        println("random exception")
        return 0.0;
    }
}

fun main()
{
    println(division("abc","def"))
    println(division("240","23"))
}