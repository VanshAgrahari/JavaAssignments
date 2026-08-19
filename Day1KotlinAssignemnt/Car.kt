package com.example.myapplication.Day1KotlinAssignemnt
//Create a class Car with properties brand (String), model (String),
//and year (Int) in the primary constructor. Add a method displayInfo() that prints a formatted description of the car.

//Create at least two Car objects and call displayInfo() on each.
//Convert the same idea into a data class named CarData with the same three properties.
// In your main(), create two CarData objects with identical values and:

data class CarData(val brand:String,val model:String ,val year:Int)

class Car(val brand:String,val model:String,val year:Int) {

    fun displayInfo()
    {
        println("Car brand is $brand \n  Car model is $model \n  Car year is $year")
    }
}

fun main()
{
    val car1= Car("Toyota","Fortunes",2024)
    val car2= Car("BMW","X5",2023)

    car1.displayInfo()
    car2.displayInfo()

    val car3=CarData("Toyota","Fortuner",2024);
    val car4=CarData("Toyota","Fortuner",2024);

    println("car3 is $car3  and car4 is $car4");
    println(car3==car4)
    val car5=car3.copy(year=2026)
    println(car5)


//    differneces between normal class and dataclass:
//    normal class does not provide methods like copy,equals(compares values in dataclass and refernces in normal class)
//    ,destructuring etc.

}

