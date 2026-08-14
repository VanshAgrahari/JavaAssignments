package com.example.myapplication.Day2Assignement;

 class UploadTask implements Runnable{
     @Override
     public void run()
     {
         for(int i=0;i<5;i++)
         {
             System.out.println("Uploading task" + " " +Thread.currentThread().getName());
             try
             {
                 Thread.sleep(5000);

             }
             catch(Exception e)
             {

             }

         }

     }

}
