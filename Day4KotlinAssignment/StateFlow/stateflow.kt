package com.example.myapplication.Day4KotlinAssignment.StateFlow
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

class counterViewModel
{
    private var _counter= MutableStateFlow(0)
    val counter: StateFlow<Int> =_counter

    fun increment()
    {
        _counter.value++;
    }

    fun decrement()
    {
        _counter.value --

    }


}

fun main()=runBlocking {
    val viewModel= counterViewModel()

    val job=launch {
        viewModel.counter.collect{
            value-> println("Counter: $value")
        }
    }

    delay(500)
    viewModel.increment()

    delay(500)
    viewModel.increment()

    delay(500)
    viewModel.decrement()

    delay(2000)
    job.cancel()

}

//1. What is the difference between `StateFlow` and normal `Flow`?
//normal flow: it gives a stream of values but cant store a particular value. while stateflow can store a particular value

//2. Why expose `StateFlow` instead of `MutableStateFlow`?
// stateflow is unchangeable while mutablestateflow is changeable by using value.
// we dont want to directly access the mutable stateflow value and change it randomly

//3. What is the initial value of `StateFlow`?
//here initial value is 0

//4. Is `StateFlow` hot or cold?
//stateflow is hot b/c whether we are collecting it or not . value can be changed