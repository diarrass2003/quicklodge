package com.quicklodge.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "favoris", 
       uniqueConstraints = @UniqueConstraint(columnNames = {"voyageur_id", "etablissement_id"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Favori {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "voyageur_id", nullable = false)
    private Voyageur voyageur;
    
    @ManyToOne
    @JoinColumn(name = "etablissement_id", nullable = false)
    private Etablissement etablissement;
}
