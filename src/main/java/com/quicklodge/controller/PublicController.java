package com.quicklodge.controller;

import com.quicklodge.dto.EtablissementDTO;
import com.quicklodge.dto.EtablissementSearchDTO;
import com.quicklodge.service.EtablissementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public")
@Tag(name = "Public", description = "API publique")
public class PublicController {
    
    @Autowired
    private EtablissementService etablissementService;
    
    @GetMapping("/etablissements")
    @Operation(summary = "Obtenir tous les établissements publics")
    public ResponseEntity<List<EtablissementDTO>> getAllPublicEtablissements() {
        return ResponseEntity.ok(etablissementService.getAllEtablissements());
    }
    
    @GetMapping("/etablissements/{id}")
    @Operation(summary = "Obtenir un établissement public par ID")
    public ResponseEntity<EtablissementDTO> getPublicEtablissementById(@PathVariable Long id) {
        return ResponseEntity.ok(etablissementService.getEtablissementById(id));
    }
    
    @PostMapping("/etablissements/search")
    @Operation(summary = "Rechercher des établissements publics")
    public ResponseEntity<List<EtablissementDTO>> searchPublicEtablissements(@RequestBody EtablissementSearchDTO searchDTO) {
        return ResponseEntity.ok(etablissementService.searchEtablissements(searchDTO));
    }
}
