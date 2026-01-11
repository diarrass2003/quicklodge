package com.quicklodge.service.impl;

import com.quicklodge.dto.AvisDTO;
import com.quicklodge.dto.request.CreateAvisRequest;
import com.quicklodge.entity.Avis;
import com.quicklodge.entity.Reservation;
import com.quicklodge.entity.enums.StatutAvis;
import com.quicklodge.exception.ResourceNotFoundException;
import com.quicklodge.mapper.AvisMapper;
import com.quicklodge.repository.AvisRepository;
import com.quicklodge.repository.ReservationRepository;
import com.quicklodge.service.AvisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AvisServiceImpl implements AvisService {
    
    @Autowired
    private AvisRepository avisRepository;
    
    @Autowired
    private ReservationRepository reservationRepository;
    
    @Autowired
    private AvisMapper avisMapper;
    
    @Override
    public AvisDTO createAvis(CreateAvisRequest request) {
        Reservation reservation = reservationRepository.findById(request.getReservationId())
            .orElseThrow(() -> new ResourceNotFoundException("Reservation", "id", request.getReservationId()));
        
        if (avisRepository.findByReservationId(request.getReservationId()).isPresent()) {
            throw new RuntimeException("Un avis existe déjà pour cette réservation");
        }
        
        Avis avis = new Avis();
        avis.setReservation(reservation);
        avis.setEtablissement(reservation.getChambre().getEtablissement());
        avis.setVoyageur(reservation.getVoyageur());
        avis.setNote(request.getNote());
        avis.setTitre(request.getTitre());
        avis.setCommentaire(request.getCommentaire());
        avis.setNoteQualite(request.getNoteQualite());
        avis.setNoteService(request.getNoteService());
        avis.setNoteRapportQualitePrix(request.getNoteRapportQualitePrix());
        avis.setNoteEmplacement(request.getNoteEmplacement());
        avis.setStatut(StatutAvis.EN_ATTENTE);
        avis.setCreatedAt(LocalDateTime.now());
        avis.setUpdatedAt(LocalDateTime.now());
        
        avis = avisRepository.save(avis);
        return avisMapper.toDTO(avis);
    }
    
    @Override
    public AvisDTO getAvisById(Long id) {
        Avis avis = avisRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Avis", "id", id));
        return avisMapper.toDTO(avis);
    }
    
    @Override
    public List<AvisDTO> getAvisByEtablissement(Long etablissementId) {
        return avisRepository.findByEtablissementIdAndStatut(etablissementId, StatutAvis.APPROUVE).stream()
            .map(avisMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public AvisDTO updateAvis(Long id, AvisDTO avisDTO) {
        Avis avis = avisRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Avis", "id", id));
        Avis updated = avisMapper.toEntity(avisDTO);
        updated.setId(avis.getId());
        updated.setUpdatedAt(LocalDateTime.now());
        avis = avisRepository.save(updated);
        return avisMapper.toDTO(avis);
    }
    
    @Override
    public void deleteAvis(Long id) {
        Avis avis = avisRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Avis", "id", id));
        avisRepository.delete(avis);
    }
    
    @Override
    public void approveAvis(Long id) {
        Avis avis = avisRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Avis", "id", id));
        avis.setStatut(StatutAvis.APPROUVE);
        avis.setUpdatedAt(LocalDateTime.now());
        avisRepository.save(avis);
    }
    
    @Override
    public void rejectAvis(Long id) {
        Avis avis = avisRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Avis", "id", id));
        avis.setStatut(StatutAvis.REJETE);
        avis.setUpdatedAt(LocalDateTime.now());
        avisRepository.save(avis);
    }
}
