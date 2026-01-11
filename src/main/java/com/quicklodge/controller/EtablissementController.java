package com.quicklodge.controller;

import com.quicklodge.dto.EtablissementDTO;
import com.quicklodge.dto.EtablissementSearchDTO;
import com.quicklodge.dto.request.CreateEtablissementRequest;
import com.quicklodge.service.EtablissementService;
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
@RequestMapping("/api/etablissements")
@Tag(name = "Etablissements", description = "API de gestion des établissements")
@SecurityRequirement(name = "Bearer Authentication")
public class EtablissementController {
    
    @Autowired
    private EtablissementService etablissementService;
    
    @PostMapping
    @Operation(summary = "Créer un établissement")
    public ResponseEntity<EtablissementDTO> createEtablissement(@Valid @RequestBody CreateEtablissementRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(etablissementService.createEtablissement(request));
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtenir un établissement par ID")
    public ResponseEntity<EtablissementDTO> getEtablissementById(@PathVariable Long id) {
        return ResponseEntity.ok(etablissementService.getEtablissementById(id));
    }
    
    @GetMapping
    @Operation(summary = "Obtenir tous les établissements")
    public ResponseEntity<List<EtablissementDTO>> getAllEtablissements() {
        return ResponseEntity.ok(etablissementService.getAllEtablissements());
    }
    
    @PostMapping("/search")
    @Operation(summary = "Rechercher des établissements")
    public ResponseEntity<List<EtablissementDTO>> searchEtablissements(@RequestBody EtablissementSearchDTO searchDTO) {
        return ResponseEntity.ok(etablissementService.searchEtablissements(searchDTO));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un établissement")
    public ResponseEntity<EtablissementDTO> updateEtablissement(@PathVariable Long id, @Valid @RequestBody EtablissementDTO etablissementDTO) {
        return ResponseEntity.ok(etablissementService.updateEtablissement(id, etablissementDTO));
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un établissement")
    public ResponseEntity<Void> deleteEtablissement(@PathVariable Long id) {
        etablissementService.deleteEtablissement(id);
        return ResponseEntity.ok().build();
    }
}
