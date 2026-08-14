package com.example.myapplication.Day3Assignment.FactoryPattern;

import com.example.myapplication.Day3Assignment.SMS;

public class NotificationFactory {
    public Notification createNotification(String type)
    {
        if(type.equalsIgnoreCase("EMAIL"))
        {
            return new Email();

        }
        else
        {
            return new SMS();

        }

    }

};
