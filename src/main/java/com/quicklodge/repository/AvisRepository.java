package com.quicklodge.repository;

import com.quicklodge.entity.Avis;
import com.quicklodge.entity.enums.StatutAvis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AvisRepository extends JpaRepository<Avis, Long> {
    
    List<Avis> findByEtablissementId(Long etablissementId);
    
    List<Avis> findByEtablissementIdAndStatut(Long etablissementId, StatutAvis statut);
    
    Optional<Avis> findByReservationId(Long reservationId);
    
    List<Avis> findByVoyageurId(Long voyageurId);
}
