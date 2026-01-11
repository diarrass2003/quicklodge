package com.quicklodge.repository;

import com.quicklodge.entity.Etablissement;
import com.quicklodge.entity.enums.StatutEtablissement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EtablissementRepository extends JpaRepository<Etablissement, Long>, CustomEtablissementRepository {
    
    List<Etablissement> findByStatut(StatutEtablissement statut);
    
    List<Etablissement> findByProprietaireId(Long proprietaireId);
}
