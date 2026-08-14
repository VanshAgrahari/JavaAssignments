package com.example.myapplication.Day3Assignment.FactoryPattern.Thread_Demo;

public class Main {
    public static void main(String[] args)
    {
        RaceCondition obj=new RaceCondition();
       Thread t1=new Thread(()->
       {
           for(int i=0;i<1000;i++)
           {
               obj.increment();
           }
       });


        Thread t2=new Thread(()->
        {
            for(int i=0;i<1000;i++)
            {
                obj.increment();
            }
        });

        t1.start();
        t2.start();

        try
        {
            Thread.sleep(2000);

        }
        catch (Exception e)
        {

        }
        System.out.println(obj.count);

    }
}
