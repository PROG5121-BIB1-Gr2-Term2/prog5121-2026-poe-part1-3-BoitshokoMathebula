package com.mycompany.registrationloginsystem;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Welcome to the Registration and Login System");
        System.out.println("--------------------------------------------");
        
        // Get user details
        System.out.print("Enter your first name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Enter your last name: ");
        String lastName = scanner.nextLine();
        
         //  PERSONALISED WELCOME MESSAGE 
        System.out.println("\n Welcome, " + firstName + " " + lastName + "! boitshoko");
        System.out.println("Let's get you registered.\n");
        
        Login userLogin = new Login(firstName, lastName);
        
        // Registration process
        System.out.println("\n--- Registration ---");
        System.out.print("Enter username (must contain _ and be ≤5 chars): ");
        String username = scanner.nextLine();
        
        System.out.print("Enter password (min 8 chars, 1 capital, 1 number, 1 special char): ");
        String password = scanner.nextLine();
        
        System.out.print("Enter South African cell number (with +27 international code): ");
        String cellNumber = scanner.nextLine();
        
        String registrationResult = userLogin.registerUser(username, password, cellNumber);
        System.out.println("\nRegistration Result:");
        System.out.println(registrationResult);
        
        
        // Login process
        if (registrationResult.contains("User registered successfully")) {
            System.out.println("\n--- Login ---");
            System.out.print("Enter username: ");
            String loginUsername = scanner.nextLine();
            
            System.out.print("Enter password: ");
            String loginPassword = scanner.nextLine();
            
            boolean loginStatus = userLogin.loginUser(loginUsername, loginPassword);
            System.out.println("\nLogin Status:");
            System.out.println(userLogin.returnLoginStatus(loginStatus));
        }
         // WHILE LOOP FOR LOGIN 
        boolean loggedIn = false;
        int loginAttempts = 0;
        int maxAttempts = 3;
        
        while (!loggedIn && loginAttempts < maxAttempts) {
            System.out.println("\n--- Login ---");
            System.out.print("Enter username: ");
            String loginUsername = scanner.nextLine();
            
            System.out.print("Enter password: ");
            String loginPassword = scanner.nextLine();
            
            boolean loginStatus = userLogin.loginUser(loginUsername, loginPassword);
            System.out.println("\nLogin Status:");
            System.out.println(userLogin.returnLoginStatus(loginStatus));
            
            if (loginStatus) {
                loggedIn = true;
            } else {
                loginAttempts++;
                int remaining = maxAttempts - loginAttempts;
                if (remaining > 0) {
                    System.out.println(remaining + " attempt(s) remaining.");
                }
            }
        }
        
        
       
        scanner.close();
    }
}