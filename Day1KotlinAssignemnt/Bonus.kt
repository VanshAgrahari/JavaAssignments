package com.example.myapplication.Day1KotlinAssignemnt

data class Student(val name:String,val marks:Int,val email:String?)

fun main() {

    val students = listOf(

        Student("Aarav", 78, "aarav@example.com"),

        Student("Diya", 55, null) ,

        Student("Aayush", 78, "ayush@example.com"),

        Student("Deepa", 55, "deepa@gmail.com"),

        Student("Aditya",90,null)

    )


    val passedStudents=students.filter{it.marks>60}.map{it.name}
    println(passedStudents)

    val email=students.map{"${it.name} and ${it.email?:"No email available"}"}
    println(email)

    val avg=(students.map{it.marks}.reduce{it1,it2->it1+it2})*(1.0)/students.size
    println(avg)




}