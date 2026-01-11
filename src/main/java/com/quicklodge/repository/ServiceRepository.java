package com.quicklodge.repository;

import com.quicklodge.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {
    
    List<Service> findByEtablissementId(Long etablissementId);
    
    List<Service> findByEtablissementIdAndDisponible(Long etablissementId, Boolean disponible);
}
