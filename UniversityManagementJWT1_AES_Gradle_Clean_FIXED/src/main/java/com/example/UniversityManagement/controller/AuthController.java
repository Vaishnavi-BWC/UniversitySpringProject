package com.example.UniversityManagement.controller;

import com.example.UniversityManagement.dto.UserDetailssecurity;
import com.example.UniversityManagement.entity.EntryData;
import com.example.UniversityManagement.repositery.EntryDatarepo;
import com.example.UniversityManagement.security.JwtService;
import com.example.UniversityManagement.security.PasswordCryptoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final PasswordCryptoService crypto;
    private final JwtService jwtService;
    private final EntryDatarepo er;

    public AuthController(JwtService jwtService, EntryDatarepo er, PasswordCryptoService crypto) {
        this.jwtService = jwtService;
        this.er = er;
        this.crypto = crypto;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody UserDetailssecurity request) {
        List<EntryData> users = er.getStudentByEmail(request.getEmail());
        if (users == null || users.isEmpty()) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }

        EntryData user = users.get(0);

        // Check password (supports plain text or AES-encrypted)
        if (!crypto.matches(request.getPass(), user.getPass())) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }

        // Migrate legacy plain password to AES
        if (user.getPass() != null && !user.getPass().startsWith("gcm::")) {
            try {
                user.setPass(crypto.encrypt(request.getPass()));
                er.save(user);
            } catch (Exception ignore) { /* ignore on best effort */ }
        }

        // Add JWT claims
        Map<String, Object> claims = new HashMap<>();
        claims.put("authorities", user.getRole());
        claims.put("scope", "COURSE_ACCESS");

        // Generate JWT token
        String token = jwtService.generateToken(user.getEmail(), claims);

        // Return as JSON
        Map<String, String> response = new HashMap<>();
        response.put("token", token);

        return ResponseEntity.ok(response);
    }
}
