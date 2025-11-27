package com.demo.beans;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Login {

    @Id
    private String email_id;
    private String password;
    private String role;   // <-- Added role field

    // default constructor
    public Login() {
        super();
    }

    // parameterized constructor
    public Login(String email_id, String password, String role) {
        super();
        this.email_id = email_id;
        this.password = password;
        this.role = role;
    }

    // getters and setters
    public String getEmail_id() {
        return email_id;
    }

    public void setEmail_id(String email_id) {
        this.email_id = email_id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "Login [email_id=" + email_id + ", password=" + password + ", role=" + role + "]";
    }
}
