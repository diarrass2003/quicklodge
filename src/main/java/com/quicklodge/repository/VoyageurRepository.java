package com.quicklodge.repository;

import com.quicklodge.entity.Voyageur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VoyageurRepository extends JpaRepository<Voyageur, Long> {
    
    Optional<Voyageur> findByUserId(Long userId);
}
