package com.quicklodge.dto;

import com.quicklodge.entity.enums.StatutEtablissement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EtablissementDTO {
    
    private Long id;
    private String nom;
    private String description;
    private String adresse;
    private String ville;
    private String codePostal;
    private String pays;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String numeroTelephone;
    private String email;
    private String siteWeb;
    private StatutEtablissement statut;
    private Integer nombreEtoiles;
    private BigDecimal noteMoyenne;
    private Integer nombreAvis;
    private Long proprietaireId;
    private String imagePrincipaleUrl;
    private List<String> images;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
