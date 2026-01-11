package com.quicklodge.repository;

import com.quicklodge.entity.TypeChambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TypeChambreRepository extends JpaRepository<TypeChambre, Long> {
}
