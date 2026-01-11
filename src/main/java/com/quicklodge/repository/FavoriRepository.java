package com.quicklodge.repository;

import com.quicklodge.entity.Favori;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriRepository extends JpaRepository<Favori, Long> {
    
    List<Favori> findByVoyageurId(Long voyageurId);
    
    Optional<Favori> findByVoyageurIdAndEtablissementId(Long voyageurId, Long etablissementId);
    
    Boolean existsByVoyageurIdAndEtablissementId(Long voyageurId, Long etablissementId);
}
