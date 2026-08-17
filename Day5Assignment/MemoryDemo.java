package com.example.myapplication.Day5Assignment;

public class MemoryDemo {

    // A simple class
    static class Student {
        String name;   // Stored inside Student object → HEAP
        int age;       // Stored inside Student object → HEAP

        // Method
        void display() {

            int marks = 90;  // Local variable → STACK

            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Marks: " + marks);
        }
    }

    public static void main(String[] args) {

        // Primitive variable → STACK
        int number = 10;

        // Primitive variable → STACK
        double price = 50.5;

        // Reference variable → STACK
        // Student object created using new → HEAP
        Student s = new Student();

        // These values are part of the Student object → HEAP
        s.name = "John";
        s.age = 20;

        // Method call → creates a stack frame
        s.display();
    }
}