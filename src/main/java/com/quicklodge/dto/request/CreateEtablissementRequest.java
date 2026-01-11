package com.quicklodge.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateEtablissementRequest {
    
    @NotBlank(message = "Nom is required")
    private String nom;
    
    private String description;
    
    @NotBlank(message = "Adresse is required")
    private String adresse;
    
    @NotBlank(message = "Ville is required")
    private String ville;
    
    private String codePostal;
    
    @NotBlank(message = "Pays is required")
    private String pays;
    
    private BigDecimal latitude;
    
    private BigDecimal longitude;
    
    private String numeroTelephone;
    
    private String email;
    
    private String siteWeb;
    
    @NotNull(message = "Nombre d'étoiles is required")
    private Integer nombreEtoiles;
    
    private String imagePrincipaleUrl;
    
    private List<String> images;
}
