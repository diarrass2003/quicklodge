package com.quicklodge.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateReservationRequest {
    
    private LocalDate dateArrivee;
    
    private LocalDate dateDepart;
    
    @Min(value = 1, message = "Nombre de personnes must be at least 1")
    private Integer nombrePersonnes;
    
    private String commentaires;
}
