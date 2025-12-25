package com.security;

import java.util.Random;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Analyze Password");
        System.out.println("2. Generate Password");
        System.out.print("Choose option: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            analyzePassword(password);
        } else if (choice == 2) {
            System.out.println("Generated Password: " + generatePassword());
        } else {
            System.out.println("Invalid choice");
        }
        sc.close();
    }

    static void analyzePassword(String password) {
        int score = 0;

        if (password.length() >= 8) score++;
        if (password.matches(".*[A-Z].*")) score++;
        if (password.matches(".*[a-z].*")) score++;
        if (password.matches(".*[0-9].*")) score++;
        if (password.matches(".*[!@#$%^&*].*")) score++;

        if (score <= 2)
            System.out.println("Password Strength: WEAK");
        else if (score <= 4)
            System.out.println("Password Strength: MEDIUM");
        else
            System.out.println("Password Strength: STRONG");
    }

    static String generatePassword() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*";
        Random r = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 12; i++) {
            sb.append(chars.charAt(r.nextInt(chars.length())));
        }
        return sb.toString();
    }
}
