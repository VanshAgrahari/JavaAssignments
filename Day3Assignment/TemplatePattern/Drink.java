package com.example.myapplication.Day3Assignment.TemplatePattern;

abstract class Drink {
    final void prepareDrink()
    {
        boilWater();
        addIngredient();
        pourIntoCup();


    }
    abstract void addIngredient();

    void boilWater()
    {
        System.out.println("Water is added");
    }

    void pourIntoCup()
    {
        System.out.println("Poured Into Cup");
    }

}


