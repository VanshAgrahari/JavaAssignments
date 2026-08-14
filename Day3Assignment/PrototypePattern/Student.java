package com.example.myapplication.Day3Assignment.PrototypePattern;

public class Student implements  Cloneable{
    String name;
    int age;
    String email;

    Student(String name,int age,String email)
    {
        this.name=name;
        this.age=age;
        this.email=email;

    }

    @Override

    public Student clone() {
        try {
            return (Student) super.clone();
        } catch (Exception e) {
           return null;
        }
    }

    public static void main(String[] args)
    {
        Student st1=new Student("Vansh",23,"vansh.agrahari@soti.net");
        Student st2=st1.clone();

        System.out.println(st2.name + " " +st2.age + " " +st2.email);
    }
}
