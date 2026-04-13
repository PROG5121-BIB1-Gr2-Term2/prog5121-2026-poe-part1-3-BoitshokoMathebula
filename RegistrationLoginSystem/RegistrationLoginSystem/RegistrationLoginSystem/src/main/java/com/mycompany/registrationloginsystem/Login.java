package com.mycompany.registrationloginsystem;

import java.util.regex.Pattern;

public class Login {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String cellNumber;

    public Login(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Check if username contains underscore and is <= 5 characters
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // Check password complexity
    public boolean checkPasswordComplexity(String password) {
        // Regex pattern for password:
        // At least 8 chars, 1 capital, 1 number, 1 special char
        String pattern = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]).{8,}$";
        return Pattern.matches(pattern, password);
    }

    // Check cell phone number format (using regex from ChatGPT with attribution)
    public boolean checkCellPhoneNumber(String cellNumber) {
        // Regex pattern for South African cell numbers with international code
        // Pattern suggested by ChatGPT (OpenAI, 2023)
        String pattern = "^\\+27\\d{9}$";
        return Pattern.matches(pattern, cellNumber);
    }

    // Register user with validation
    public String registerUser(String username, String password, String cellNumber) {
        boolean usernameValid = checkUserName(username);
        boolean passwordValid = checkPasswordComplexity(password);
        boolean cellNumberValid = checkCellPhoneNumber(cellNumber);

        if (!usernameValid) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!passwordValid) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!cellNumberValid) {
            return "Cell phone number is incorrectly formatted or does not contain international code.";
        }

        // If all valid, store the credentials
        this.username = username;
        this.password = password;
        this.cellNumber = cellNumber;

        return "Username successfully captured.\n" +
               "Password successfully captured.\n" +
               "Cell phone number successfully added.\n" +
               "User registered successfully!";
    }

    // Login user with credentials check
    public boolean loginUser(String username, String password) {
        return username.equals(this.username) && password.equals(this.password);
    }

    // Return login status message
    public String returnLoginStatus(boolean loginStatus) {
        if (loginStatus) {
            return "Welcome " + firstName + "," + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // Getters for testing
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getCellNumber() {
        return cellNumber;
    }
}