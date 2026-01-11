package com.quicklodge.repository;

import com.quicklodge.entity.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaiementRepository extends JpaRepository<Paiement, Long> {
    
    Optional<Paiement> findByNumeroTransaction(String numeroTransaction);
    
    List<Paiement> findByReservationId(Long reservationId);
}
