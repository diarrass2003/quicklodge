package com.quicklodge.service.impl;

import com.quicklodge.dto.ReservationDTO;
import com.quicklodge.dto.ReservationSearchDTO;
import com.quicklodge.dto.request.CreateReservationRequest;
import com.quicklodge.dto.request.UpdateReservationRequest;
import com.quicklodge.entity.Chambre;
import com.quicklodge.entity.Reservation;
import com.quicklodge.entity.Voyageur;
import com.quicklodge.entity.enums.StatutReservation;
import com.quicklodge.exception.BusinessException;
import com.quicklodge.exception.ResourceNotFoundException;
import com.quicklodge.mapper.ReservationMapper;
import com.quicklodge.repository.ChambreRepository;
import com.quicklodge.repository.ReservationRepository;
import com.quicklodge.repository.VoyageurRepository;
import com.quicklodge.security.SecurityService;
import com.quicklodge.service.ReservationService;
import com.quicklodge.util.DateUtils;
import com.quicklodge.util.PriceCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ReservationServiceImpl implements ReservationService {
    
    @Autowired
    private ReservationRepository reservationRepository;
    
    @Autowired
    private ChambreRepository chambreRepository;
    
    @Autowired
    private VoyageurRepository voyageurRepository;
    
    @Autowired
    private ReservationMapper reservationMapper;
    
    @Autowired
    private SecurityService securityService;
    
    @Override
    public ReservationDTO createReservation(CreateReservationRequest request) {
        Chambre chambre = chambreRepository.findById(request.getChambreId())
            .orElseThrow(() -> new ResourceNotFoundException("Chambre", "id", request.getChambreId()));
        
        com.quicklodge.entity.User currentUser = securityService.getCurrentUser();
        Voyageur voyageur = voyageurRepository.findByUserId(currentUser.getId())
            .orElseThrow(() -> new ResourceNotFoundException("Voyageur", "userId", currentUser.getId()));
        
        // Vérifier les conflits de dates
        List<Reservation> existingReservations = reservationRepository
            .findByChambreIdAndDateArriveeLessThanEqualAndDateDepartGreaterThanEqual(
                request.getChambreId(), request.getDateArrivee(), request.getDateDepart());
        
        if (!existingReservations.isEmpty()) {
            throw new BusinessException("La chambre n'est pas disponible pour ces dates");
        }
        
        int nombreNuits = (int) DateUtils.calculateDaysBetween(request.getDateArrivee(), request.getDateDepart());
        if (nombreNuits <= 0) {
            throw new BusinessException("La date de départ doit être après la date d'arrivée");
        }
        
        Reservation reservation = new Reservation();
        reservation.setVoyageur(voyageur);
        reservation.setChambre(chambre);
        reservation.setDateArrivee(request.getDateArrivee());
        reservation.setDateDepart(request.getDateDepart());
        reservation.setNombrePersonnes(request.getNombrePersonnes());
        reservation.setNombreNuits(nombreNuits);
        reservation.setPrixTotal(PriceCalculator.calculateReservationPrice(chambre.getPrixNuit(), nombreNuits));
        reservation.setStatut(StatutReservation.EN_ATTENTE);
        reservation.setCommentaires(request.getCommentaires());
        reservation.setCreatedAt(LocalDateTime.now());
        reservation.setUpdatedAt(LocalDateTime.now());
        
        reservation = reservationRepository.save(reservation);
        return reservationMapper.toDTO(reservation);
    }
    
    @Override
    public ReservationDTO getReservationById(Long id) {
        Reservation reservation = reservationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Reservation", "id", id));
        return reservationMapper.toDTO(reservation);
    }
    
    @Override
    public ReservationDTO getReservationByNumero(String numeroReservation) {
        Reservation reservation = reservationRepository.findByNumeroReservation(numeroReservation)
            .orElseThrow(() -> new ResourceNotFoundException("Reservation", "numeroReservation", numeroReservation));
        return reservationMapper.toDTO(reservation);
    }
    
    @Override
    public List<ReservationDTO> getReservationsByVoyageur(Long voyageurId) {
        return reservationRepository.findByVoyageurId(voyageurId).stream()
            .map(reservationMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<ReservationDTO> searchReservations(ReservationSearchDTO searchDTO) {
        List<Reservation> reservations;
        if (searchDTO.getVoyageurId() != null) {
            reservations = reservationRepository.findByVoyageurId(searchDTO.getVoyageurId());
        } else if (searchDTO.getEtablissementId() != null) {
            reservations = reservationRepository.findByChambreEtablissementId(searchDTO.getEtablissementId());
        } else {
            reservations = reservationRepository.findAll();
        }
        return reservations.stream()
            .map(reservationMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public ReservationDTO updateReservation(Long id, UpdateReservationRequest request) {
        Reservation reservation = reservationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Reservation", "id", id));
        
        if (request.getDateArrivee() != null) reservation.setDateArrivee(request.getDateArrivee());
        if (request.getDateDepart() != null) reservation.setDateDepart(request.getDateDepart());
        if (request.getNombrePersonnes() != null) reservation.setNombrePersonnes(request.getNombrePersonnes());
        if (request.getCommentaires() != null) reservation.setCommentaires(request.getCommentaires());
        
        if (request.getDateArrivee() != null && request.getDateDepart() != null) {
            int nombreNuits = (int) DateUtils.calculateDaysBetween(request.getDateArrivee(), request.getDateDepart());
            reservation.setNombreNuits(nombreNuits);
            reservation.setPrixTotal(PriceCalculator.calculateReservationPrice(
                reservation.getChambre().getPrixNuit(), nombreNuits));
        }
        
        reservation.setUpdatedAt(LocalDateTime.now());
        reservation = reservationRepository.save(reservation);
        return reservationMapper.toDTO(reservation);
    }
    
    @Override
    public void cancelReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Reservation", "id", id));
        reservation.setStatut(StatutReservation.ANNULEE);
        reservation.setUpdatedAt(LocalDateTime.now());
        reservationRepository.save(reservation);
    }
    
    @Override
    public void deleteReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Reservation", "id", id));
        reservationRepository.delete(reservation);
    }
}
