package com.example.authservice1.payload;

public class RegisterRequest {
    public String nom;
    public String email;
    public String motDePasse;
    public String role; // optional: "CLIENT" or "ADMIN"
}
