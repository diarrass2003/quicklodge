package com.quicklodge.dto;

import com.quicklodge.entity.enums.StatutReservation;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    
    private Long id;
    private String numeroReservation;
    private Long voyageurId;
    private Long chambreId;
    private LocalDate dateArrivee;
    private LocalDate dateDepart;
    private Integer nombrePersonnes;
    private Integer nombreNuits;
    private BigDecimal prixTotal;
    private StatutReservation statut;
    private String commentaires;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
