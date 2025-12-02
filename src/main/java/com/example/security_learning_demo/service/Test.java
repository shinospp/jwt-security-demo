package com.example.security_learning_demo.service;

import java.util.Base64;

public class Test {

    public static void main(String[] args) {
        String base64Key = "qLJ9mXdtzj4o7OyqUJc5qLk8D9nKwzE38yB/3dp0xsA=";

        // Decode the base64 key to raw bytes
        byte[] keyBytes = Base64.getDecoder().decode(base64Key);

        // Convert to hex string (safe to paste in most tools)
        String hexKey = bytesToHex(keyBytes);
        System.out.println("Hex key (paste this in JWT validation tool if it supports hex):");
        System.out.println(hexKey);

        // Try to convert to UTF-8 string (may contain gibberish, so not recommended)
        String utf8Key = new String(keyBytes);
        System.out.println("\nUTF-8 key (may not work if contains non-printable chars):");
        System.out.println(utf8Key);
    }

    // Helper to convert byte[] to hex string
    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
