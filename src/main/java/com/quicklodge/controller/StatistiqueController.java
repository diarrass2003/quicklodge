package com.quicklodge.controller;

import com.quicklodge.dto.StatistiqueDTO;
import com.quicklodge.service.StatistiqueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/statistiques")
@Tag(name = "Statistiques", description = "API de gestion des statistiques")
@SecurityRequirement(name = "Bearer Authentication")
public class StatistiqueController {
    
    @Autowired
    private StatistiqueService statistiqueService;
    
    @GetMapping("/global")
    @Operation(summary = "Obtenir les statistiques globales")
    public ResponseEntity<StatistiqueDTO> getGlobalStatistics() {
        return ResponseEntity.ok(statistiqueService.getGlobalStatistics());
    }
    
    @GetMapping("/etablissement/{etablissementId}")
    @Operation(summary = "Obtenir les statistiques d'un établissement")
    public ResponseEntity<StatistiqueDTO> getStatisticsByEtablissement(@PathVariable Long etablissementId) {
        return ResponseEntity.ok(statistiqueService.getStatisticsByEtablissement(etablissementId));
    }
}
