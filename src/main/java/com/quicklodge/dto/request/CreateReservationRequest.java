package com.quicklodge.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateReservationRequest {
    
    @NotNull(message = "Chambre ID is required")
    private Long chambreId;
    
    @NotNull(message = "Date d'arrivée is required")
    @Future(message = "Date d'arrivée must be in the future")
    private LocalDate dateArrivee;
    
    @NotNull(message = "Date de départ is required")
    @Future(message = "Date de départ must be in the future")
    private LocalDate dateDepart;
    
    @NotNull(message = "Nombre de personnes is required")
    @Min(value = 1, message = "Nombre de personnes must be at least 1")
    private Integer nombrePersonnes;
    
    private String commentaires;
}
