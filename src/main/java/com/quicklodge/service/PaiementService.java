package com.quicklodge.service;

import com.quicklodge.dto.PaiementDTO;

import java.util.List;

public interface PaiementService {
    
    PaiementDTO createPaiement(PaiementDTO paiementDTO);
    
    PaiementDTO getPaiementById(Long id);
    
    List<PaiementDTO> getPaiementsByReservation(Long reservationId);
    
    PaiementDTO processPaiement(PaiementDTO paiementDTO);
}
