package com.example.myapplication.Day2Assignement;

public class MainSectionB {
    public static void main(String[] args)
    {
        Runnable thread1=new DownloadTask();
        Thread t1=new Thread(thread1,"Download-thread");


        Runnable thread2=new UploadTask();
        Thread t2=new Thread(thread2,"Upload-thread");


        try
        {
            t1.start();

            t2.start();
            t1.join();
            t2.join();
        }
        catch(Exception e)
        {

        }

        System.out.println("All task completed");

    }
}
