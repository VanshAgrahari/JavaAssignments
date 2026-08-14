package com.example.myapplication.Day3Assignment.StatePattern;

class OnState implements LightState {

    @Override
    public void pressButton(Light light) {

        System.out.println("Light is ON. Turning OFF.");
        light.setState(new OffState());
    }
}
