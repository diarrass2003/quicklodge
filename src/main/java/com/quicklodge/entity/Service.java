package com.quicklodge.entity;

import com.quicklodge.entity.enums.TypeService;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "services")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Service {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 200)
    private String nom;
    
    @Column(length = 1000)
    private String description;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "type_service", nullable = false)
    private TypeService typeService;
    
    @ManyToOne
    @JoinColumn(name = "etablissement_id", nullable = false)
    private Etablissement etablissement;
    
    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private CategorieService categorie;
    
    @Column(name = "prix", precision = 10, scale = 2)
    private BigDecimal prix;
    
    @Column(name = "est_gratuit")
    private Boolean estGratuit = false;
    
    @Column(name = "disponible")
    private Boolean disponible = true;
    
    @Column(name = "image_url")
    private String imageUrl;
}
