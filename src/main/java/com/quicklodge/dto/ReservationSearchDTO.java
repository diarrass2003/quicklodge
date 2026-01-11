package com.quicklodge.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationSearchDTO {
    
    private Long voyageurId;
    private Long etablissementId;
    private Long chambreId;
    private LocalDate dateDebut;
    private LocalDate dateFin;
}
