package com.quicklodge.dto;

import com.quicklodge.entity.enums.TypeService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServiceDTO {
    
    private Long id;
    private String nom;
    private String description;
    private TypeService typeService;
    private Long etablissementId;
    private Long categorieId;
    private BigDecimal prix;
    private Boolean estGratuit;
    private Boolean disponible;
    private String imageUrl;
}
