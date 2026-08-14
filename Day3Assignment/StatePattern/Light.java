package com.example.myapplication.Day3Assignment.StatePattern;

class Light {

    private LightState state;

    public Light() {

        state = new OffState();
    }

    public void setState(LightState state) {

        this.state = state;
    }

    public void pressButton() {

        state.pressButton(this);
    }
}
