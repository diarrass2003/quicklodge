package com.quicklodge.controller;

import com.quicklodge.dto.LoginDTO;
import com.quicklodge.dto.RegisterDTO;
import com.quicklodge.dto.TokenDTO;
import com.quicklodge.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "API d'authentification")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/login")
    @Operation(summary = "Connexion", description = "Authentifier un utilisateur")
    public ResponseEntity<TokenDTO> login(@Valid @RequestBody LoginDTO loginDTO) {
        TokenDTO token = authService.login(loginDTO);
        return ResponseEntity.ok(token);
    }
    
    @PostMapping("/register")
    @Operation(summary = "Inscription", description = "Créer un nouveau compte utilisateur")
    public ResponseEntity<TokenDTO> register(@Valid @RequestBody RegisterDTO registerDTO) {
        TokenDTO token = authService.register(registerDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(token);
    }
}
