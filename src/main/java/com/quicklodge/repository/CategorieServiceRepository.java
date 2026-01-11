package com.quicklodge.repository;

import com.quicklodge.entity.CategorieService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategorieServiceRepository extends JpaRepository<CategorieService, Long> {
}
