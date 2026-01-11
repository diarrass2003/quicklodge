package com.quicklodge.repository;

import com.quicklodge.entity.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Long> {
    
    List<Promotion> findByEtablissementId(Long etablissementId);
    
    List<Promotion> findByEtablissementIdAndActif(Long etablissementId, Boolean actif);
    
    Optional<Promotion> findByCodePromotion(String codePromotion);
    
    List<Promotion> findByDateDebutLessThanEqualAndDateFinGreaterThanEqualAndActif(
            LocalDate date, LocalDate date2, Boolean actif);
}
