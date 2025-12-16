package com.example.authservice1.controller;

import com.example.authservice1.model.Utilisateur;
import com.example.authservice1.payload.JwtResponse;
import com.example.authservice1.payload.LoginRequest;
import com.example.authservice1.payload.RegisterRequest;
import com.example.authservice1.repository.UtilisateurRepository;
import com.example.authservice1.security.JwtUtils;
import com.example.authservice1.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtUtils jwtUtils;
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthService authService, JwtUtils jwtUtils,
                          UtilisateurRepository utilisateurRepository,
                          PasswordEncoder passwordEncoder) {
        this.authService = authService;
        this.jwtUtils = jwtUtils;
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        Utilisateur saved = authService.register(request);
        return ResponseEntity.ok("User registered with id: " + saved.getId());
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Optional<Utilisateur> userOpt = utilisateurRepository.findByEmail(request.email);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        Utilisateur user = userOpt.get();
        if (!passwordEncoder.matches(request.motDePasse, user.getMotDePasse())) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        String token = jwtUtils.generateJwtToken(user.getEmail());
        JwtResponse resp = new JwtResponse(token, user.getId(), user.getEmail(), user.getNom(), user.getRole().name());
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication authentication) {
        if (authentication == null) {
            return ResponseEntity.status(401).body("Not authenticated");
        }
        String email = (String) authentication.getPrincipal();
        Optional<Utilisateur> userOpt = utilisateurRepository.findByEmail(email);
        if (userOpt.isEmpty()) return ResponseEntity.status(404).body("User not found");
        Utilisateur u = userOpt.get();
        // return safe data without password
        return ResponseEntity.ok(new JwtResponse(null, u.getId(), u.getEmail(), u.getNom(), u.getRole().name()));
    }
}