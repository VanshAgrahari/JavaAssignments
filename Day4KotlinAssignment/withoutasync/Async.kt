package com.example.myapplication.Day4KotlinAssignment.withoutasync
//# Problem 4 — `launch` vs `async`
//
//**10 Marks | 15 minutes**
//
//Create two suspend functions:
//
//```kotlin
//suspend fun fetchUser(): String
//```
//
//Wait **2 seconds** and return `"User Data"`.
//
//```kotlin
//suspend fun fetchPosts(): List<String>
//```
//
//Wait **3 seconds** and return:
//
//```
//["Post 1", "Post 2", "Post 3"]
//```
//
//### Step 1
//
//Execute them sequentially.
//
//Measure the total execution time.
//
//### Step 2
//
//Execute them concurrently using:
//
//```kotlin
//async { }
//await()
//```
//
//Measure the total execution time.
//
//### Expected observation
//
//```
//Sequential ≈ 5 seconds
//Parallel   ≈ 3 seconds
//```
//
//### Questions
//
//1. What is the difference between `launch` and `async`?
// launch returns job and is generally used when we want nothing as
// output while async return deferred object and generally used when we want something in output

//2. What is `Deferred`?
//Deferred is an object  return by async and using await we can print output

//3. When should you prefer `launch`?
// launch is used generally launch new coroutine  where we want to only perform write operation dont want to get output from it.

//4. When should you use `async/await`?
// when we want a output from coroutine we get a deferred object and using await we can get value inside deferred object


import kotlinx.coroutines.*

suspend fun fetchUser():String
{
    delay(2000)
    return "User Data"
}

suspend fun UserData():List<String>
{
    delay(3000)
    return listOf("Post1","Post2","Post3")
}


//fun main()=runBlocking {
//    val t1=System.currentTimeMillis()
//    println("Main started " )
//    val user=fetchUser()
//    val data=UserData()
//    println(user)
//    println(data)
//    println("Main finished ")
//    val t2=System.currentTimeMillis()
//    println("time taken is ${t2-t1}")
//
//}

fun main()=runBlocking {
    val starttime=System.currentTimeMillis()
    val deferred1=async {
        fetchUser()

    }
    val deferred2=async {
        UserData()

    }

    val user=deferred1.await()
    println(user)

    val details=deferred2.await()
    println(details)

    val endtime=System.currentTimeMillis()

    println("time taken=${endtime-starttime}")

}