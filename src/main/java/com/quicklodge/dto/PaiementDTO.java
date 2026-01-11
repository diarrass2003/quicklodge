package com.quicklodge.dto;

import com.quicklodge.entity.enums.MethodePaiement;
import com.quicklodge.entity.enums.StatutPaiement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaiementDTO {
    
    private Long id;
    private String numeroTransaction;
    private Long reservationId;
    private MethodePaiement methodePaiement;
    private BigDecimal montant;
    private StatutPaiement statut;
    private LocalDateTime datePaiement;
    private String detailsTransaction;
    private LocalDateTime createdAt;
}
