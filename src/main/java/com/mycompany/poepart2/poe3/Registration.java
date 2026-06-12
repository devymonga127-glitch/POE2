/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poe3;

/**
 *
 * @author Student
 */
import java.util.regex.Pattern;

public class Registration {

    // Ensures username contains an underscore and is 5 characters or fewer
    public boolean checkUserName(String username) {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    // Ensures password contains >= 8 chars, an uppercase letter, a number, and a special char
    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false;
        
        boolean hasUppercase = !password.equals(password.toLowerCase());
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecial = Pattern.compile("[^a-zA-Z0-9]").matcher(password).find();

        return hasUppercase && hasDigit && hasSpecial;
    }

    // Ensures cellphone number aligns with international '+27' formatting followed by 9 digits
    public boolean checkPhoneNumber(String cellphone) {
        if (cellphone == null) return false;
        String regex = "^\\+27\\d{9}$"; 
        return Pattern.matches(regex, cellphone);
    }

    public String registerUser(String firstName, String lastName, String username, String password, String cellphone) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkPhoneNumber(cellphone)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        return "The user has successfully registered";
    }
}
