package com.example.myapplication.Day3Assignment.StrategyPattern;

public class Main {
    public static void main(String[] args)
    {
        Payment payment1=new DebitCard();
        Payment payment2=new UPI();
        payment1.pay();
        payment2.pay();

    }
}
