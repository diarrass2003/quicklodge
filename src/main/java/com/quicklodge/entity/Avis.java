package com.quicklodge.entity;

import com.quicklodge.entity.enums.StatutAvis;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "avis")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Avis {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "reservation_id", nullable = false, unique = true)
    private Reservation reservation;
    
    @ManyToOne
    @JoinColumn(name = "etablissement_id", nullable = false)
    private Etablissement etablissement;
    
    @ManyToOne
    @JoinColumn(name = "voyageur_id", nullable = false)
    private Voyageur voyageur;
    
    @Column(nullable = false)
    private Integer note;
    
    @Column(name = "titre", length = 200)
    private String titre;
    
    @Column(name = "commentaire", columnDefinition = "TEXT")
    private String commentaire;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutAvis statut = StatutAvis.EN_ATTENTE;
    
    @Column(name = "note_qualite")
    private Integer noteQualite;
    
    @Column(name = "note_service")
    private Integer noteService;
    
    @Column(name = "note_rapport_qualite_prix")
    private Integer noteRapportQualitePrix;
    
    @Column(name = "note_emplacement")
    private Integer noteEmplacement;
    
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
