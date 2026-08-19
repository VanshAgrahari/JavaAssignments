package com.example.myapplication.Day1KotlinAssignemnt


fun findUser(id:Int): String?
{
    if(id==1)
    {
        return "A";
    }
    else
    {
        return null
    }
}
fun main() {
    //Declare var email: String? = null. Write code that safely prints the length of the email, or prints 0 if it is null — do this in one line using ?. and ?:.
    var email: String? = "vanshagraharig600@gmail.com"
    email = null
    val len = email?.length ?: 0
    println("$email $len")


    //Write a function findUser(id: Int): String? that returns a name for id == 1 ("Aarav") and null
// for anything else. Call it with both a valid and an invalid id, and safely handle both results using ?.let { }.
    val id1: String? = findUser(1)
    val id2: String? = findUser(2)

    id1?.let {
        println("inside id1 $id1")
    }

    id2?.let {
        println("inside id2 $id2")
    }

    //Deliberately write a line using !! on a variable you know is null, run it, and paste the exception message as a comment. Then rewrite the same line safely without !!
    val x: String? = null
   // println(x!!.length)
//    Exception in thread "main" java.lang.NullPointerException
//	at com.example.myapplication.Day1KotlinAssignemnt.Section4Kt.main(Section4.kt:38)
//	at com.example.myapplication.Day1KotlinAssignemnt.Section4Kt.main(Section4.kt)

    println(x?.length?:0)

}