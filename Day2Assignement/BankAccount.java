package com.example.myapplication.Day2Assignement;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class BankAccount {
    private int balance = 1000;

    public synchronized void withdraw(int amount) {
        // implement this safely
        if(this.balance>amount)
        {
            System.out.println("witdraw successfull from" + Thread.currentThread().getName());
            this.balance-=300;
            System.out.println("remaining balance is " + this.balance);



        }
        else
        {
            System.out.println("witdraw not successfull from" + Thread.currentThread().getName());
            System.out.println("remaining balance is " + this.balance);

        }
    }

    public int getBalance() {
        return balance;
    }

    public static void main(String[] args)
    {
        BankAccount myaccount=new BankAccount();
        ExecutorService executor=Executors.newFixedThreadPool(5);
        for(int i=0;i<5;i++)
        {
            executor.submit(()->myaccount.withdraw(300));
        }

         executor.shutdown();
        try{
            executor.awaitTermination(10, TimeUnit.SECONDS);
        }
        catch(Exception e)
        {

        }


        System.out.println(myaccount.getBalance());
    }
}
