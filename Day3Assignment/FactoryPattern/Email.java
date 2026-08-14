package com.example.myapplication.Day3Assignment.FactoryPattern;

import com.example.myapplication.Day3Assignment.Notification;

class Email implements Notification {
     @Override
     public void msg()
     {
         System.out.println("Email msg");
     }

}
