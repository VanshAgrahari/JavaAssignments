package com.example.myapplication.Day5Assignment;
//Create a Java program that:
//Takes a password from user
//Hashes it using SHA-256
//Prints the hash value
//Example
//Password:
//Java123
//SHA-256:
//        8a7df79d8d7d7...
//Bonus: Compare two passwords by hashing.
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Scanner;

public class Program2PasswordHashing {
    public static void main(String[] args) throws Exception {

        // Take password from user
        Scanner scanner = new Scanner(System.in);

        System.out.print("Password: ");
        String password = scanner.nextLine();

        // Create SHA-256 hash
        MessageDigest md = MessageDigest.getInstance("SHA-256");

        byte[] hashBytes =
                md.digest(password.getBytes(StandardCharsets.UTF_8));

        // Convert hash bytes to hexadecimal
        StringBuilder hash = new StringBuilder();

        for (byte b : hashBytes) {
            hash.append(String.format("%02x", b));
        }

        // Print hash
        System.out.println("SHA-256:");
        System.out.println(hash);

        scanner.close();
    }


}
