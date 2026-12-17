
package com.main;

public class User {

    private String name;
    private String email;
    private String password;

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Registration Method
    public boolean registration() {
        return name != null && !name.trim().isEmpty()
                && email != null && email.contains("@")
                && password != null && password.length() >= 6;
    }

    // Login Method
    public boolean login(String username, String password) {
        return "Neha".equals(username) && "2004".equals(password);
    }

    // Logout Method
    public boolean logout() {
        return true;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
