package com.quicklodge.entity;

import com.quicklodge.entity.enums.StatutReservation;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "reservations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Reservation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "numero_reservation", unique = true, nullable = false, length = 50)
    private String numeroReservation;
    
    @ManyToOne
    @JoinColumn(name = "voyageur_id", nullable = false)
    private Voyageur voyageur;
    
    @ManyToOne
    @JoinColumn(name = "chambre_id", nullable = false)
    private Chambre chambre;
    
    @Column(name = "date_arrivee", nullable = false)
    private LocalDate dateArrivee;
    
    @Column(name = "date_depart", nullable = false)
    private LocalDate dateDepart;
    
    @Column(name = "nombre_personnes", nullable = false)
    private Integer nombrePersonnes;
    
    @Column(name = "nombre_nuits")
    private Integer nombreNuits;
    
    @Column(name = "prix_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixTotal;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutReservation statut = StatutReservation.EN_ATTENTE;
    
    @Column(length = 1000)
    private String commentaires;
    
    @OneToMany(mappedBy = "reservation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Paiement> paiements = new ArrayList<>();
    
    @OneToMany(mappedBy = "reservation", cascade = CascadeType.ALL)
    private List<ServiceReserve> servicesReserves = new ArrayList<>();
    
    @OneToOne(mappedBy = "reservation", cascade = CascadeType.ALL)
    private Avis avis;
    
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    public void generateNumeroReservation() {
        if (numeroReservation == null) {
            numeroReservation = "RES-" + System.currentTimeMillis();
        }
    }
}
