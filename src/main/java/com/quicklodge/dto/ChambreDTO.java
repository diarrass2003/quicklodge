package com.quicklodge.dto;

import com.quicklodge.entity.enums.StatutChambre;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChambreDTO {
    
    private Long id;
    private String numero;
    private Long etablissementId;
    private Long typeChambreId;
    private StatutChambre statut;
    private BigDecimal prixNuit;
    private String description;
    private List<String> images;
}
