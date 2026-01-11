package com.quicklodge.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateAvisRequest {
    
    @NotNull(message = "Reservation ID is required")
    private Long reservationId;
    
    @NotNull(message = "Note is required")
    @Min(value = 1, message = "Note must be at least 1")
    @Max(value = 5, message = "Note must be at most 5")
    private Integer note;
    
    private String titre;
    
    private String commentaire;
    
    @Min(value = 1, message = "Note qualité must be at least 1")
    @Max(value = 5, message = "Note qualité must be at most 5")
    private Integer noteQualite;
    
    @Min(value = 1, message = "Note service must be at least 1")
    @Max(value = 5, message = "Note service must be at most 5")
    private Integer noteService;
    
    @Min(value = 1, message = "Note rapport qualité/prix must be at least 1")
    @Max(value = 5, message = "Note rapport qualité/prix must be at most 5")
    private Integer noteRapportQualitePrix;
    
    @Min(value = 1, message = "Note emplacement must be at least 1")
    @Max(value = 5, message = "Note emplacement must be at most 5")
    private Integer noteEmplacement;
}
