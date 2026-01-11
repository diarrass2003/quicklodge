package com.quicklodge.controller;

import com.quicklodge.dto.ChambreDTO;
import com.quicklodge.service.ChambreService;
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
@RequestMapping("/api/chambres")
@Tag(name = "Chambres", description = "API de gestion des chambres")
@SecurityRequirement(name = "Bearer Authentication")
public class ChambreController {
    
    @Autowired
    private ChambreService chambreService;
    
    @PostMapping
    @Operation(summary = "Créer une chambre")
    public ResponseEntity<ChambreDTO> createChambre(@Valid @RequestBody ChambreDTO chambreDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(chambreService.createChambre(chambreDTO));
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtenir une chambre par ID")
    public ResponseEntity<ChambreDTO> getChambreById(@PathVariable Long id) {
        return ResponseEntity.ok(chambreService.getChambreById(id));
    }
    
    @GetMapping("/etablissement/{etablissementId}")
    @Operation(summary = "Obtenir les chambres d'un établissement")
    public ResponseEntity<List<ChambreDTO>> getChambresByEtablissement(@PathVariable Long etablissementId) {
        return ResponseEntity.ok(chambreService.getChambresByEtablissement(etablissementId));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une chambre")
    public ResponseEntity<ChambreDTO> updateChambre(@PathVariable Long id, @Valid @RequestBody ChambreDTO chambreDTO) {
        return ResponseEntity.ok(chambreService.updateChambre(id, chambreDTO));
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une chambre")
    public ResponseEntity<Void> deleteChambre(@PathVariable Long id) {
        chambreService.deleteChambre(id);
        return ResponseEntity.ok().build();
    }
}
