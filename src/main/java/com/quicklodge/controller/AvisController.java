package com.quicklodge.controller;

import com.quicklodge.dto.AvisDTO;
import com.quicklodge.dto.request.CreateAvisRequest;
import com.quicklodge.service.AvisService;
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
@RequestMapping("/api/avis")
@Tag(name = "Avis", description = "API de gestion des avis")
@SecurityRequirement(name = "Bearer Authentication")
public class AvisController {
    
    @Autowired
    private AvisService avisService;
    
    @PostMapping
    @Operation(summary = "Créer un avis")
    public ResponseEntity<AvisDTO> createAvis(@Valid @RequestBody CreateAvisRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(avisService.createAvis(request));
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtenir un avis par ID")
    public ResponseEntity<AvisDTO> getAvisById(@PathVariable Long id) {
        return ResponseEntity.ok(avisService.getAvisById(id));
    }
    
    @GetMapping("/etablissement/{etablissementId}")
    @Operation(summary = "Obtenir les avis d'un établissement")
    public ResponseEntity<List<AvisDTO>> getAvisByEtablissement(@PathVariable Long etablissementId) {
        return ResponseEntity.ok(avisService.getAvisByEtablissement(etablissementId));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un avis")
    public ResponseEntity<AvisDTO> updateAvis(@PathVariable Long id, @Valid @RequestBody AvisDTO avisDTO) {
        return ResponseEntity.ok(avisService.updateAvis(id, avisDTO));
    }
    
    @PostMapping("/{id}/approve")
    @Operation(summary = "Approuver un avis")
    public ResponseEntity<Void> approveAvis(@PathVariable Long id) {
        avisService.approveAvis(id);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{id}/reject")
    @Operation(summary = "Rejeter un avis")
    public ResponseEntity<Void> rejectAvis(@PathVariable Long id) {
        avisService.rejectAvis(id);
        return ResponseEntity.ok().build();
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un avis")
    public ResponseEntity<Void> deleteAvis(@PathVariable Long id) {
        avisService.deleteAvis(id);
        return ResponseEntity.ok().build();
    }
}
