package org.example.model;

// Represents an employee account stored in the demo database.
public class Employee {
    private final String id;
    private String password;
    private final String email;
    private final boolean admin;

    public Employee(String id, String password, String email) {
        this(id, password, email, false);
    }

    public Employee(String id, String password, String email, boolean admin) {
        this.id = id;
        this.password = password;
        this.email = email;
        this.admin = admin;
    }

    public String getId() { return id; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
    public boolean isAdmin() { return admin; }
    public void setPassword(String password) { this.password = password; }
}
