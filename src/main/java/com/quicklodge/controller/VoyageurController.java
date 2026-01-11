package com.quicklodge.controller;

import com.quicklodge.dto.VoyageurDTO;
import com.quicklodge.service.VoyageurService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/voyageurs")
@Tag(name = "Voyageurs", description = "API de gestion des voyageurs")
@SecurityRequirement(name = "Bearer Authentication")
public class VoyageurController {
    
    @Autowired
    private VoyageurService voyageurService;
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtenir un voyageur par ID")
    public ResponseEntity<VoyageurDTO> getVoyageurById(@PathVariable Long id) {
        return ResponseEntity.ok(voyageurService.getVoyageurById(id));
    }
    
    @GetMapping("/user/{userId}")
    @Operation(summary = "Obtenir un voyageur par ID utilisateur")
    public ResponseEntity<VoyageurDTO> getVoyageurByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(voyageurService.getVoyageurByUserId(userId));
    }
    
    @PostMapping
    @Operation(summary = "Créer un voyageur")
    public ResponseEntity<VoyageurDTO> createVoyageur(@Valid @RequestBody VoyageurDTO voyageurDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(voyageurService.createVoyageur(voyageurDTO));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un voyageur")
    public ResponseEntity<VoyageurDTO> updateVoyageur(@PathVariable Long id, @Valid @RequestBody VoyageurDTO voyageurDTO) {
        return ResponseEntity.ok(voyageurService.updateVoyageur(id, voyageurDTO));
    }
    
    @GetMapping
    @Operation(summary = "Obtenir tous les voyageurs")
    public ResponseEntity<List<VoyageurDTO>> getAllVoyageurs() {
        return ResponseEntity.ok(voyageurService.getAllVoyageurs());
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un voyageur")
    public ResponseEntity<Void> deleteVoyageur(@PathVariable Long id) {
        voyageurService.deleteVoyageur(id);
        return ResponseEntity.ok().build();
    }
}
