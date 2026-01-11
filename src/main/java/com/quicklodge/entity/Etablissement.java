package com.quicklodge.entity;

import com.quicklodge.entity.enums.StatutEtablissement;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "etablissements")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Etablissement {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 200)
    private String nom;
    
    @Column(length = 1000)
    private String description;
    
    @Column(nullable = false, length = 500)
    private String adresse;
    
    @Column(nullable = false, length = 100)
    private String ville;
    
    @Column(name = "code_postal", length = 10)
    private String codePostal;
    
    @Column(nullable = false, length = 100)
    private String pays;
    
    @Column(precision = 10, scale = 8)
    private BigDecimal latitude;
    
    @Column(precision = 11, scale = 8)
    private BigDecimal longitude;
    
    @Column(name = "numero_telephone", length = 20)
    private String numeroTelephone;
    
    @Column(name = "email", length = 100)
    private String email;
    
    @Column(name = "site_web", length = 200)
    private String siteWeb;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutEtablissement statut = StatutEtablissement.EN_ATTENTE;
    
    @Column(name = "nombre_etoiles")
    private Integer nombreEtoiles;
    
    @Column(name = "note_moyenne", precision = 3, scale = 2)
    private BigDecimal noteMoyenne;
    
    @Column(name = "nombre_avis")
    private Integer nombreAvis = 0;
    
    @ManyToOne
    @JoinColumn(name = "proprietaire_id", nullable = false)
    private User proprietaire;
    
    @OneToMany(mappedBy = "etablissement", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Chambre> chambres = new ArrayList<>();
    
    @OneToMany(mappedBy = "etablissement", cascade = CascadeType.ALL)
    private List<Avis> avis = new ArrayList<>();
    
    @Column(name = "image_principale_url")
    private String imagePrincipaleUrl;
    
    @ElementCollection
    @CollectionTable(name = "etablissement_images", joinColumns = @JoinColumn(name = "etablissement_id"))
    @Column(name = "image_url")
    private List<String> images = new ArrayList<>();
    
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
