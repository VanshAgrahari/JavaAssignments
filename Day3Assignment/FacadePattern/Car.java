package com.example.myapplication.Day3Assignment.FacadePattern;

public class Car {
    private Engine engine;
    private Battery battery;
    private Fuel fuel;

    Car()
    {
        engine=new Engine();
        battery =new Battery();
        fuel=new Fuel();
    }

    public void start()
    {
        engine.start();
        battery.check();
        fuel.full();


    }

    public static void main(String[] args)
    {
        Car car=new Car();
        car.start();
    }
}
