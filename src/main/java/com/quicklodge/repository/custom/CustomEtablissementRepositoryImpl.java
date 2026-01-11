package com.quicklodge.repository.custom;

import com.quicklodge.entity.Etablissement;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomEtablissementRepositoryImpl implements CustomEtablissementRepository {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    @Override
    public List<Etablissement> searchEtablissements(
            String ville, String pays, 
            BigDecimal minLatitude, BigDecimal maxLatitude,
            BigDecimal minLongitude, BigDecimal maxLongitude,
            Integer nombreEtoiles, BigDecimal prixMin, BigDecimal prixMax) {
        
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Etablissement> query = cb.createQuery(Etablissement.class);
        Root<Etablissement> root = query.from(Etablissement.class);
        
        List<Predicate> predicates = new ArrayList<>();
        
        if (ville != null && !ville.isEmpty()) {
            predicates.add(cb.equal(cb.lower(root.get("ville")), ville.toLowerCase()));
        }
        
        if (pays != null && !pays.isEmpty()) {
            predicates.add(cb.equal(cb.lower(root.get("pays")), pays.toLowerCase()));
        }
        
        if (nombreEtoiles != null) {
            predicates.add(cb.equal(root.get("nombreEtoiles"), nombreEtoiles));
        }
        
        query.where(predicates.toArray(new Predicate[0]));
        query.orderBy(cb.desc(root.get("noteMoyenne")));
        
        TypedQuery<Etablissement> typedQuery = entityManager.createQuery(query);
        return typedQuery.getResultList();
    }
}
