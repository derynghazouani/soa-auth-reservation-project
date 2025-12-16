package com.example.authservice1.payload;

public class JwtResponse {
    public String token;
    public String type = "Bearer";
    public Long id;
    public String email;
    public String nom;
    public String role;

    public JwtResponse(String token, Long id, String email, String nom, String role) {
        this.token = token;
        this.id = id;
        this.email = email;
        this.nom = nom;
        this.role = role;
    }
}
