package com.quicklodge.repository;

import com.quicklodge.entity.Chambre;
import com.quicklodge.entity.enums.StatutChambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    
    List<Chambre> findByEtablissementId(Long etablissementId);
    
    List<Chambre> findByEtablissementIdAndStatut(Long etablissementId, StatutChambre statut);
}
