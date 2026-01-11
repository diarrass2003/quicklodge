package com.quicklodge.service;

import com.quicklodge.dto.ReservationDTO;
import com.quicklodge.dto.ReservationSearchDTO;
import com.quicklodge.dto.request.CreateReservationRequest;
import com.quicklodge.dto.request.UpdateReservationRequest;

import java.util.List;

public interface ReservationService {
    
    ReservationDTO createReservation(CreateReservationRequest request);
    
    ReservationDTO getReservationById(Long id);
    
    ReservationDTO getReservationByNumero(String numeroReservation);
    
    List<ReservationDTO> getReservationsByVoyageur(Long voyageurId);
    
    List<ReservationDTO> searchReservations(ReservationSearchDTO searchDTO);
    
    ReservationDTO updateReservation(Long id, UpdateReservationRequest request);
    
    void cancelReservation(Long id);
    
    void deleteReservation(Long id);
}
