package com.quicklodge.controller;

import com.quicklodge.dto.ReservationDTO;
import com.quicklodge.dto.ReservationSearchDTO;
import com.quicklodge.dto.request.CreateReservationRequest;
import com.quicklodge.dto.request.UpdateReservationRequest;
import com.quicklodge.service.ReservationService;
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
@RequestMapping("/api/reservations")
@Tag(name = "Reservations", description = "API de gestion des réservations")
@SecurityRequirement(name = "Bearer Authentication")
public class ReservationController {
    
    @Autowired
    private ReservationService reservationService;
    
    @PostMapping
    @Operation(summary = "Créer une réservation")
    public ResponseEntity<ReservationDTO> createReservation(@Valid @RequestBody CreateReservationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.createReservation(request));
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtenir une réservation par ID")
    public ResponseEntity<ReservationDTO> getReservationById(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.getReservationById(id));
    }
    
    @GetMapping("/numero/{numeroReservation}")
    @Operation(summary = "Obtenir une réservation par numéro")
    public ResponseEntity<ReservationDTO> getReservationByNumero(@PathVariable String numeroReservation) {
        return ResponseEntity.ok(reservationService.getReservationByNumero(numeroReservation));
    }
    
    @GetMapping("/voyageur/{voyageurId}")
    @Operation(summary = "Obtenir les réservations d'un voyageur")
    public ResponseEntity<List<ReservationDTO>> getReservationsByVoyageur(@PathVariable Long voyageurId) {
        return ResponseEntity.ok(reservationService.getReservationsByVoyageur(voyageurId));
    }
    
    @PostMapping("/search")
    @Operation(summary = "Rechercher des réservations")
    public ResponseEntity<List<ReservationDTO>> searchReservations(@RequestBody ReservationSearchDTO searchDTO) {
        return ResponseEntity.ok(reservationService.searchReservations(searchDTO));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une réservation")
    public ResponseEntity<ReservationDTO> updateReservation(@PathVariable Long id, @Valid @RequestBody UpdateReservationRequest request) {
        return ResponseEntity.ok(reservationService.updateReservation(id, request));
    }
    
    @PostMapping("/{id}/cancel")
    @Operation(summary = "Annuler une réservation")
    public ResponseEntity<Void> cancelReservation(@PathVariable Long id) {
        reservationService.cancelReservation(id);
        return ResponseEntity.ok().build();
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une réservation")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id) {
        reservationService.deleteReservation(id);
        return ResponseEntity.ok().build();
    }
}
