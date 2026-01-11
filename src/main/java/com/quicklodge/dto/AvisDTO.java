package com.quicklodge.dto;

import com.quicklodge.entity.enums.StatutAvis;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AvisDTO {
    
    private Long id;
    private Long reservationId;
    private Long etablissementId;
    private Long voyageurId;
    private Integer note;
    private String titre;
    private String commentaire;
    private StatutAvis statut;
    private Integer noteQualite;
    private Integer noteService;
    private Integer noteRapportQualitePrix;
    private Integer noteEmplacement;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
