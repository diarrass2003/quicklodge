package com.quicklodge.repository.custom;

import com.quicklodge.entity.Etablissement;

import java.math.BigDecimal;
import java.util.List;

public interface CustomEtablissementRepository {
    
    List<Etablissement> searchEtablissements(
            String ville, 
            String pays, 
            BigDecimal minLatitude, 
            BigDecimal maxLatitude,
            BigDecimal minLongitude, 
            BigDecimal maxLongitude,
            Integer nombreEtoiles,
            BigDecimal prixMin,
            BigDecimal prixMax
    );
}
