package com.quicklodge.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "type_chambres")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TypeChambre {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 100)
    private String nom;
    
    @Column(length = 500)
    private String description;
    
    @Column(name = "capacite_max")
    private Integer capaciteMax;
    
    @Column(name = "surface_m2")
    private Integer surfaceM2;
    
    @ElementCollection
    @CollectionTable(name = "type_chambre_equipements", joinColumns = @JoinColumn(name = "type_chambre_id"))
    @Column(name = "equipement")
    private java.util.List<String> equipements = new java.util.ArrayList<>();
}
