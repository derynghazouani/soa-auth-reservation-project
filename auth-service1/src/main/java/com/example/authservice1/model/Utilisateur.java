package com.example.authservice1.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import com.example.authservice1.model.Role;
@Entity
@Table(name = "utilisateur")
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="nom", length=100, nullable=false)
    private String nom;

    @Column(name="email", length=150, nullable=false, unique=true)
    private String email;

    @Column(name="mot_de_passe", length=255, nullable=false)
    private String motDePasse;

    @Enumerated(EnumType.STRING)
    @Column(name="role", length=20, nullable=false)
    private Role role = Role.CLIENT;

    @Column(name="date_creation", nullable=false)
    private LocalDateTime dateCreation = LocalDateTime.now();

    // Constructors
    public Utilisateur() {}

    public Utilisateur(String nom, String email, String motDePasse, Role role) {
        this.nom = nom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.role = role;
    }

    // Getters and setters (generate with IntelliJ)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
}
