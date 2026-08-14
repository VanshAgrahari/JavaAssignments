package com.example.myapplication.Day2Assignement;

class Counter {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }

    public static void main(String[] args)
    {
        Counter obj=new Counter();
        Thread t1=new Thread(()->
        {
            for(int i=0;i<10000;i++)
            {
                obj.increment();
            }
        });

        Thread t2=new Thread(()->
        {
            for(int i=0;i<10000;i++)
            {
                obj.increment();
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

        System.out.println(obj.getCount());

    };

}

//Part 3 — Explain:
//
//Why can the original code produce a value below 20,000?
//   due to race condition both were using the counter at same time sometimes.

//Why does synchronized solve this particular problem?
//   it only allows one thread at one time

//Bonus (up to 5 marks): Replace synchronized with AtomicInteger and explain the difference.
  //it will work because in atomic integer increment does not happen in steps while it happend at a once;



