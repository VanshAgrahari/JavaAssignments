package com.example.myapplication.Day3KotlinAssignment

//1. Find the largest of three numbers.
fun getmax(num1:Int,num2:Int,num3:Int)
{
    val num1=23;
    val num2=67;
    val num3=12;

    val ans=kotlin.math.max(num1,kotlin.math.max(num2,num3))
    println(ans)
}
//2. Check whether a number is prime.
fun checkPrime(num:Int):Boolean
{
    if(num==1) return false

    for(i in 2..kotlin.math.sqrt(num.toDouble()).toInt())
    {
        if(num%i==0)
        {
            return false;
        }

    }
    return true;
}

//3. Reverse a string.
fun reverseString(str:String): String
{
    return str.reversed()
}

//4. Count vowels in a string.
fun countVowel(str:String): Int{
    var count:Int=0;
    val li=listOf('a','e','i','o','u')
    for(i in 0..str.length-1)
    {
        if(li.contains(str[i]) )
        {
            count++
        }
    }
    return count
}
//5. Find duplicate elements in a list.
fun dupliacteNumber(li:List<Int>):List<Int>
{
    val li1=mutableListOf<Int>()
    val li2=mutableListOf<Int>()

    li.forEach {
        if((it in li1))
        {
            li2.add(it)
        }
        else
        {
            li1.add(it)
        }
    }

    return li2

}

//6. Find all even numbers from a list using `filter`.
fun getEvenNumer(li:List<Int>):List<Int>
{
    val li1=li.filter{it%2==0}
    return li1
}




//7. Create a `data class Employee` and print its details.
data class Employee(val name:String,var age:Int)
{
    fun getdetails():String
    {
        return "name:$name and age: $age"
    }
}

//8. Write an extension function to check whether a string is a palindrome.
fun String.checkPalindrome():Boolean
{
    var i=0;
    var j=this.length-1
    while(i<j)
    {
        if(this[i]!=this[j])
            return false;

        i++;
        j--;

    }
    return true
}
//9. Demonstrate `let`, `apply`, and `also`.
class User(val name:String,var age:Int,var id:Int)
{
    fun getDetails()
    {
        println("name:$name,age:$age,id:$id")
    }
}

//10. Create a `sealed class Result` with `Success` and `Error` and handle it using `when`..
sealed class Result {
    data class Success(val message:String):Result()

    data class Error(val message:String):Result()
}

fun handleResult(result: Result) {

    when (result) {
        is Result.Success -> {
            println("Success : ${result.message}")
        }

        is Result.Error -> {
            println("Error: ${result.message}")
        }
    }
}





fun main()
{



//2. Check whether a number is prime.
      println(checkPrime(63))

    println(reverseString("abc"))

    println(countVowel("vanshagrahari"))

    val li=listOf(1,2,3,5,5,6,2,8)
    println(dupliacteNumber(li))

    val e1=Employee("vansh",23)
    println(e1.getdetails())

    //let
    val a:String?="Vansh"
    val u1=User("ashish",34,111)
    a?.let {
        println(it.length)
        println(it.length)
    }
//let
    u1.let {
        println(it.name)
    }


//    apply
    val u2=u1.apply {
        this.id=100
        this.age=95
    }

    println(u2.id)
    println(u1.id)

//    also

    val u3=u1.also {
        it.age=78
    }

    println(u2.age)
    println(u3.age)


    val got=Result.Success("You got it");
    handleResult(got)


}