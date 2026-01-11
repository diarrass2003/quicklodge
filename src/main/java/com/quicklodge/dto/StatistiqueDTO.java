package com.quicklodge.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatistiqueDTO {
    
    private Long totalReservations;
    private Long totalEtablissements;
    private Long totalVoyageurs;
    private BigDecimal revenusTotaux;
    private Map<String, Long> reservationsParMois;
    private Map<String, BigDecimal> revenusParMois;
}
