package com.example.myapplication.Day5Assignment;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Scanner;

public class BonusProgram2 {

    public static String hashPassword(String password) throws Exception {

        MessageDigest md = MessageDigest.getInstance("SHA-256");

        byte[] hashBytes =
                md.digest(password.getBytes(StandardCharsets.UTF_8));

        StringBuilder hash = new StringBuilder();

        for (byte b : hashBytes) {
            hash.append(String.format("%02x", b));
        }

        return hash.toString();
    }

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first password: ");
        String password1 = scanner.nextLine();

        System.out.print("Enter second password: ");
        String password2 = scanner.nextLine();

        String hash1 = hashPassword(password1);
        String hash2 = hashPassword(password2);

        System.out.println("\nHash 1: " + hash1);
        System.out.println("Hash 2: " + hash2);

        if (hash1.equals(hash2)) {
            System.out.println("\nPasswords are the same.");
        } else {
            System.out.println("\nPasswords are different.");
        }

        scanner.close();
    }
}