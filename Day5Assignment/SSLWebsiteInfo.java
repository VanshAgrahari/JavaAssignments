package com.example.myapplication.Day5Assignment;

import javax.net.ssl.HttpsURLConnection;
import java.net.URL;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;

public class SSLWebsiteInfo {

    public static void main(String[] args) throws Exception {

        // Website URL
        String website = "https://google.com";

        // Create URL object
        URL url = new URL(website);

        // Open HTTPS connection
        HttpsURLConnection connection =
                (HttpsURLConnection) url.openConnection();

        // Connect to the website
        connection.connect();

        // Website Name
        System.out.println("Website Name: " + url.getHost());

        // Protocol
        System.out.println("Protocol: " + url.getProtocol());

        // Cipher Suite
        System.out.println("Cipher Suite: " + connection.getCipherSuite());

        // Get certificates
        Certificate[] certificates =
                connection.getServerCertificates();

        // Get the first certificate
        X509Certificate certificate =
                (X509Certificate) certificates[0];

        // Certificate Type
        System.out.println("Certificate Type: "
                + certificate.getType());

        // Close connection
        connection.disconnect();
    }
}