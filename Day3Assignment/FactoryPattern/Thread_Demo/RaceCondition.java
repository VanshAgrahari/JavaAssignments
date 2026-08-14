package com.example.myapplication.Day3Assignment.FactoryPattern.Thread_Demo;

public class RaceCondition {
    int count=0;
    public synchronized void increment()
    {
        this.count++;
    }
}
