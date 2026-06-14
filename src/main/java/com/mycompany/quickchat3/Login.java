/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat3;

import java.util.regex.Pattern;

/**
 *
 * @author Home
 */
class Login {
    
    
    // These variables store the user data after successful registration
    private String registeredUsername;
    private String registeredPassword;
    private String registeredFirstName;
    private String registeredLastName;
    private String registeredCellNumber;

    // --- Validation Methods ---

    public boolean checkUserName(String username) {
        // Must contain an underscore and be 5 characters or less
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        // Requirements: 8+ chars, capital, number, special character
        if (password.length() < 8) return false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            if (Character.isDigit(c)) hasDigit = true;
            // Check for non-alphanumeric character
            if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }

        return hasUpper && hasDigit && hasSpecial;
    }

    public boolean checkCellPhoneNumber(String cellNumber) {
        /* 
           Regex explanation: 
           ^\\+27  : Starts with South African code +27
           [0-9]   : Followed by digits
           {1,10}$ : The numeric part must be between 1 and 10 digits long
        */
        String regex = "^\\+27[0-9]{1,10}$";
        return Pattern.matches(regex, cellNumber);
    }

    // --- Main Functionality Methods ---

    public String registerUser(String username, String password, String firstName, String lastName, String cellNumber) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }

        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        
        if (!checkCellPhoneNumber(cellNumber)) {
            return "Cell phone number incorrectly formatted or does not contain international code; please correct the number and try again.";
        }

        // If all checks pass, save the data
        this.registeredUsername = username;
        this.registeredPassword = password;
        this.registeredFirstName = firstName;
        this.registeredLastName = lastName;
        this.registeredCellNumber = cellNumber;

        return "User has been registered successfully.";
    }

    public boolean loginUser(String username, String password) {
        // Verify if entered details match stored registration details
        return username.equals(this.registeredUsername) && password.equals(this.registeredPassword);
    }

    public String returnLoginStatus(boolean isLoggedIn) {
        if (isLoggedIn) {
            return "Welcome " + registeredFirstName + ", " + registeredLastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}
