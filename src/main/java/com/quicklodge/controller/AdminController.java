package com.quicklodge.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "Admin", description = "API d'administration")
@SecurityRequirement(name = "Bearer Authentication")
public class AdminController {
    
    @GetMapping("/health")
    @Operation(summary = "Vérifier la santé de l'application")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("OK");
    }
}
