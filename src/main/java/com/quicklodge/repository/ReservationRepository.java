package com.quicklodge.repository;

import com.quicklodge.entity.Reservation;
import com.quicklodge.entity.enums.StatutReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    
    Optional<Reservation> findByNumeroReservation(String numeroReservation);
    
    List<Reservation> findByVoyageurId(Long voyageurId);
    
    List<Reservation> findByChambreId(Long chambreId);
    
    List<Reservation> findByChambreEtablissementId(Long etablissementId);
    
    List<Reservation> findByStatut(StatutReservation statut);
    
    List<Reservation> findByChambreIdAndDateArriveeLessThanEqualAndDateDepartGreaterThanEqual(
            Long chambreId, LocalDate dateArrivee, LocalDate dateDepart);
}
