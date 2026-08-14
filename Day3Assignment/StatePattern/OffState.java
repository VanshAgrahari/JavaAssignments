package com.example.myapplication.Day3Assignment.StatePattern;

class OffState implements LightState {

    @Override
    public void pressButton(Light light) {

        System.out.println("Light is OFF. Turning ON.");

        light.setState(new OnState());
    }
}

