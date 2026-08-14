package com.example.myapplication.Day3Assignment.StrategyPattern;

public class DebitCard implements Payment {
    @Override
    public void pay()
    {
        System.out.println("Paid via DebitCard");
    }
}
