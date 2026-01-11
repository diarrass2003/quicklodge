package com.quicklodge.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "disponibilites", 
       uniqueConstraints = @UniqueConstraint(columnNames = {"chambre_id", "date"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Disponibilite {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "chambre_id", nullable = false)
    private Chambre chambre;
    
    @Column(nullable = false)
    private LocalDate date;
    
    @Column(nullable = false)
    private Boolean disponible = true;
    
    @Column(name = "prix_specifique", precision = 10, scale = 2)
    private java.math.BigDecimal prixSpecifique;
}
