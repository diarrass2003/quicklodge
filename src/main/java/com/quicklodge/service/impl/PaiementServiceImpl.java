package com.quicklodge.service.impl;

import com.quicklodge.dto.PaiementDTO;
import com.quicklodge.entity.Paiement;
import com.quicklodge.entity.Reservation;
import com.quicklodge.entity.enums.StatutPaiement;
import com.quicklodge.exception.ResourceNotFoundException;
import com.quicklodge.repository.PaiementRepository;
import com.quicklodge.repository.ReservationRepository;
import com.quicklodge.service.PaiementService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class PaiementServiceImpl implements PaiementService {
    
    @Autowired
    private PaiementRepository paiementRepository;
    
    @Autowired
    private ReservationRepository reservationRepository;
    
    @Autowired
    private ModelMapper modelMapper;
    
    @Override
    public PaiementDTO createPaiement(PaiementDTO paiementDTO) {
        Reservation reservation = reservationRepository.findById(paiementDTO.getReservationId())
            .orElseThrow(() -> new ResourceNotFoundException("Reservation", "id", paiementDTO.getReservationId()));
        
        Paiement paiement = modelMapper.map(paiementDTO, Paiement.class);
        paiement.setReservation(reservation);
        paiement.setNumeroTransaction(UUID.randomUUID().toString());
        paiement.setStatut(StatutPaiement.EN_ATTENTE);
        paiement.setCreatedAt(LocalDateTime.now());
        paiement.setUpdatedAt(LocalDateTime.now());
        
        paiement = paiementRepository.save(paiement);
        return toDTO(paiement);
    }
    
    @Override
    public PaiementDTO getPaiementById(Long id) {
        Paiement paiement = paiementRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Paiement", "id", id));
        return toDTO(paiement);
    }
    
    @Override
    public List<PaiementDTO> getPaiementsByReservation(Long reservationId) {
        return paiementRepository.findByReservationId(reservationId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public PaiementDTO processPaiement(PaiementDTO paiementDTO) {
        Paiement paiement = paiementRepository.findById(paiementDTO.getId())
            .orElseThrow(() -> new ResourceNotFoundException("Paiement", "id", paiementDTO.getId()));
        
        // Simuler le traitement du paiement
        paiement.setStatut(StatutPaiement.PAYE);
        paiement.setDatePaiement(LocalDateTime.now());
        paiement.setUpdatedAt(LocalDateTime.now());
        
        paiement = paiementRepository.save(paiement);
        return toDTO(paiement);
    }
    
    private PaiementDTO toDTO(Paiement paiement) {
        PaiementDTO dto = modelMapper.map(paiement, PaiementDTO.class);
        if (paiement.getReservation() != null) {
            dto.setReservationId(paiement.getReservation().getId());
        }
        return dto;
    }
}
