package com.nagrat.model;

public class User {
    // Initialise private variables
    private int userID;
    private String email;
    private String username;
    private String password;

    // Public getters
    public int getUserID() {
        return this.userID;
    }

    public String getEmail() {
        return this.email;
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }

    // Public setters
    public void setUserID(int newuserID) {
        this.userID = newuserID;
    }

    public void setEmail(String newEmail) {
        this.email = newEmail;
    }

    public void setUsername(String newUsername) {
        this.username = newUsername;
    }
    
    public void setPassword(String newPassword) {
        this.password = newPassword;
    }
}
