package com.example.myapplication.Day1KotlinAssignemnt

//Write a function calculateArea(length: Double, breadth: Double): Double that returns the area of a rectangle. Write it as a single-expression function.
//
//Write a function printInvoice(item: String, quantity: Int = 1, price: Double) with a default value for quantity. Call it twice — once using the default, and once overriding it using named arguments.
//
//Write a function isEven(n: Int): Boolean and use it inside a loop (1 to 10) to print only the even numbers.

fun calculateArea(val1:Double,val2:Double):Double=val1*val2;
fun invoice(item:String="pencil",quantity:Int=1,price:Double=12.0)
{
    println("item is $item  quantity is $quantity  price is $price")
}

val isEven:(Int)->Boolean={a:Int -> a%2==0}

fun main()
{
    val area =calculateArea(21.4,12.6);
    println("area of rectangle is $area")
    invoice();
    invoice(quantity=2,item="Pen",price=21.8);

    var i:Int=1;
    while(i<=10)
    {
        if(isEven(i))
        {
            println(i)
        }
        i++
    }

}