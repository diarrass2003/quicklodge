package com.quicklodge.dto;

import com.quicklodge.entity.enums.Badge;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoyageurDTO {
    
    private Long id;
    private Long userId;
    private LocalDate dateNaissance;
    private String numeroPieceIdentite;
    private String typePieceIdentite;
    private String adresse;
    private String ville;
    private String codePostal;
    private String pays;
    private Badge badge;
    private Integer pointsFidelite;
    private String preferencesAlimentaires;
    private String preferencesParticulieres;
}
