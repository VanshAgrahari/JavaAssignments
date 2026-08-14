package com.example.myapplication.Day3Assignment.Singleton;

 public class Database {
    private static Database instance;
    private Database()
    {

    }

    public static synchronized Database getInstance()
    {
        if(instance==null)
        {
            instance=new Database();

        }
            return instance;

    }

    public static void main(String[] args)
    {
       Database db1=Database.getInstance();
       Database db2=Database.getInstance();

       System.out.println(db1==db2);

    }
}
