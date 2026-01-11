package com.quicklodge.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EtablissementSearchDTO {
    
    private String ville;
    private String pays;
    private Integer nombreEtoiles;
    private BigDecimal prixMin;
    private BigDecimal prixMax;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private Double rayonKm;
}
