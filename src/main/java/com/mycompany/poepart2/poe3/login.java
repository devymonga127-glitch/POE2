/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poe3;

/**
 *
 * @author Student
 */
public class login {
    private user registeredUser;

    // Receives the generated user object from main to establish data linkage
    public void setRegisteredUser(user registeredUser) {
        this.registeredUser = registeredUser;
    }

    // Verifies credentials against the linked user object
    public boolean loginUser(String username, String password) {
        if (registeredUser == null) return false;
        return registeredUser.getUsername().equals(username) && registeredUser.getPassword().equals(password);
    }

    // Returns customized verification string status to print to the console
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + registeredUser.getFirstName() + ", " + registeredUser.getLastName() + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}