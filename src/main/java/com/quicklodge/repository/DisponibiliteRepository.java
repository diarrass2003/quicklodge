package com.quicklodge.repository;

import com.quicklodge.entity.Disponibilite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface DisponibiliteRepository extends JpaRepository<Disponibilite, Long> {
    
    List<Disponibilite> findByChambreId(Long chambreId);
    
    Optional<Disponibilite> findByChambreIdAndDate(Long chambreId, LocalDate date);
    
    List<Disponibilite> findByChambreIdAndDateBetween(Long chambreId, LocalDate startDate, LocalDate endDate);
}
