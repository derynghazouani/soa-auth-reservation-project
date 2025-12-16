package com.example.authservice1.service;

import com.example.authservice1.model.Role;
import com.example.authservice1.model.Utilisateur;
import com.example.authservice1.payload.RegisterRequest;
import com.example.authservice1.repository.UtilisateurRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Utilisateur register(RegisterRequest req) {
        if (utilisateurRepository.existsByEmail(req.email)) {
            throw new RuntimeException("Email already used");
        }
        Role role = Role.CLIENT;
        if (req.role != null && req.role.equalsIgnoreCase("ADMIN")) {
            role = Role.ADMIN;
        }
        Utilisateur u = new Utilisateur();
        u.setNom(req.nom);
        u.setEmail(req.email);
        u.setMotDePasse(passwordEncoder.encode(req.motDePasse));
        u.setRole(role);
        return utilisateurRepository.save(u);
    }
}
