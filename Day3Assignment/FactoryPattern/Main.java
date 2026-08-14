package com.example.myapplication.Day3Assignment.FactoryPattern;

public class Main {

    public static void main(String []args)
    {

    NotificationFactory factory=new NotificationFactory();
    Notification notification=factory.createNotification("Email");
    notification.msg();

    }
}


