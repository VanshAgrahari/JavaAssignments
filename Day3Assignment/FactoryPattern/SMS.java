package com.example.myapplication.Day3Assignment.FactoryPattern;

class SMS implements Notification {

    @Override
    public void msg()
    {
        System.out.println("SMS notification");
    }
}
