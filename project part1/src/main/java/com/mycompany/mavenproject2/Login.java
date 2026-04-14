package com.mycompany.mavenproject2;

import java.util.HashMap;
import java.util.IntSummaryStatistics;
import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, String> users = new HashMap<>();
        boolean running = true;

        while (running) {
            System.out.println("\n=== WhatsApp Front Door ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 1) {
                // Registration
                System.out.print("Enter a username: ");
                String username = scanner.nextLine();

                if (users.containsKey(username)) {
                    System.out.println("Username already exists. Try another.");
                } else {
                    System.out.print("Enter a password: ");
                    String password = scanner.nextLine();
                    users.put(username, password);
                    System.out.println("Registration successful!");
                }

            } else if (choice == 2) {
                // Login
                System.out.print("Enter username: ");
                String username = scanner.nextLine();

                if (users.containsKey(username)) {
                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();

                    boolean passwordMatch = users.get(username).equals(password);

                    if (passwordMatch) {
                        System.out.println("Login successful! Welcome " + username);
                    } else {
                        System.out.println("Login failed: Incorrect password.");
                    }
                } else {
                    System.out.println("Login failed: Username not found.");
                }

            } else if (choice == 3) {
                running = false;
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }
}