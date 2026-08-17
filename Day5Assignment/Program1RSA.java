//Part 2 – Hands-on Programming (50 Marks)
//Program 1 – RSA Encryption & Decryption (15 Marks)
//Create a Java program that:
//Generates RSA Public and Private Keys
//Encrypts a String using Public Key
//Decrypts it using Private Key
//Prints:
//Original Message
//Encrypted Text
//Decrypted Message
package com.example.myapplication.Day5Assignment;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Base64;
import javax.crypto.Cipher;

public class Program1RSA {

    public static void main(String[] args) throws Exception {

        // 1. Generate RSA Public and Private Keys
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);

        KeyPair keyPair = keyPairGenerator.generateKeyPair();

        // 2. Get Public and Private Keys
        var publicKey = keyPair.getPublic();
        var privateKey = keyPair.getPrivate();

        // Original message
        String originalMessage = "Hello Java";

        // 3. Encrypt using Public Key
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);

        byte[] encryptedBytes =
                cipher.doFinal(originalMessage.getBytes(StandardCharsets.UTF_8));

        // Convert encrypted bytes to readable Base64 text
        String encryptedText =
                Base64.getEncoder().encodeToString(encryptedBytes);

        // 4. Decrypt using Private Key
        cipher.init(Cipher.DECRYPT_MODE, privateKey);

        byte[] decryptedBytes =
                cipher.doFinal(Base64.getDecoder().decode(encryptedText));

        String decryptedMessage =
                new String(decryptedBytes, StandardCharsets.UTF_8);

        // 5. Print results
        System.out.println("Original Message: " + originalMessage);
        System.out.println("Encrypted Text: " + encryptedText);
        System.out.println("Decrypted Message: " + decryptedMessage);
    }
}


