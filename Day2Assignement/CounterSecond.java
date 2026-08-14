package com.example.myapplication.Day2Assignement;

import java.util.concurrent.atomic.AtomicInteger;

public class CounterSecond {
    static AtomicInteger count=new AtomicInteger(0);

    public static void main(String[] args)
    {
            Thread t1=new Thread(()->{
                for(int i=0;i<1000;i++)
                {
                    count.incrementAndGet();

                }
            });

            Thread t2=new Thread(()->
            {
                for(int i=0;i<1000;i++)
                {
                    count.incrementAndGet();
                }

            });

            t1.start();
            t2.start();
            try
            {
                t1.join();
                t2.join();
            }
            catch(Exception e)
            {


            }

            System.out.println(count.get());


    }
}

