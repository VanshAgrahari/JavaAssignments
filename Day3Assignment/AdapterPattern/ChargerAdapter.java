package com.example.myapplication.Day3Assignment.AdapterPattern;

public class ChargerAdapter implements Charger {
    OldCharger charger=new OldCharger();
    @Override
    public  void charge()
    {
        charger.oldCharge();
    }

    public static void main(String[] args)
    {
        Charger ch=new ChargerAdapter();
        ch.charge();


    }
}
