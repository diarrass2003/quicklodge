package com.quicklodge.entity;

import com.quicklodge.entity.enums.StatutChambre;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "chambres")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Chambre {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 50)
    private String numero;
    
    @ManyToOne
    @JoinColumn(name = "etablissement_id", nullable = false)
    private Etablissement etablissement;
    
    @ManyToOne
    @JoinColumn(name = "type_chambre_id")
    private TypeChambre typeChambre;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutChambre statut = StatutChambre.DISPONIBLE;
    
    @Column(name = "prix_nuit", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixNuit;
    
    @Column(length = 1000)
    private String description;
    
    @ElementCollection
    @CollectionTable(name = "chambre_images", joinColumns = @JoinColumn(name = "chambre_id"))
    @Column(name = "image_url")
    private List<String> images = new ArrayList<>();
    
    @OneToMany(mappedBy = "chambre", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Disponibilite> disponibilites = new ArrayList<>();
    
    @OneToMany(mappedBy = "chambre")
    private List<Reservation> reservations = new ArrayList<>();
}
