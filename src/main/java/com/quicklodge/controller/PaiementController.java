package com.quicklodge.controller;

import com.quicklodge.dto.PaiementDTO;
import com.quicklodge.service.PaiementService;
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
@RequestMapping("/api/paiements")
@Tag(name = "Paiements", description = "API de gestion des paiements")
@SecurityRequirement(name = "Bearer Authentication")
public class PaiementController {
    
    @Autowired
    private PaiementService paiementService;
    
    @PostMapping
    @Operation(summary = "Créer un paiement")
    public ResponseEntity<PaiementDTO> createPaiement(@Valid @RequestBody PaiementDTO paiementDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paiementService.createPaiement(paiementDTO));
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtenir un paiement par ID")
    public ResponseEntity<PaiementDTO> getPaiementById(@PathVariable Long id) {
        return ResponseEntity.ok(paiementService.getPaiementById(id));
    }
    
    @GetMapping("/reservation/{reservationId}")
    @Operation(summary = "Obtenir les paiements d'une réservation")
    public ResponseEntity<List<PaiementDTO>> getPaiementsByReservation(@PathVariable Long reservationId) {
        return ResponseEntity.ok(paiementService.getPaiementsByReservation(reservationId));
    }
    
    @PostMapping("/{id}/process")
    @Operation(summary = "Traiter un paiement")
    public ResponseEntity<PaiementDTO> processPaiement(@PathVariable Long id, @Valid @RequestBody PaiementDTO paiementDTO) {
        paiementDTO.setId(id);
        return ResponseEntity.ok(paiementService.processPaiement(paiementDTO));
    }
}
