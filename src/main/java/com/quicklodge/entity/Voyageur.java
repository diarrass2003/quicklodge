package com.quicklodge.entity;

import com.quicklodge.entity.enums.Badge;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "voyageurs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Voyageur {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
    
    @Column(name = "date_naissance")
    private LocalDate dateNaissance;
    
    @Column(name = "numero_piece_identite", length = 50)
    private String numeroPieceIdentite;
    
    @Column(name = "type_piece_identite", length = 50)
    private String typePieceIdentite;
    
    @Column(length = 500)
    private String adresse;
    
    @Column(length = 100)
    private String ville;
    
    @Column(length = 10)
    private String codePostal;
    
    @Column(length = 100)
    private String pays;
    
    @Enumerated(EnumType.STRING)
    private Badge badge = Badge.NOUVEAU;
    
    @Column(name = "points_fidelite")
    private Integer pointsFidelite = 0;
    
    @Column(name = "preferences_alimentaires", length = 500)
    private String preferencesAlimentaires;
    
    @Column(name = "preferences_particulieres", columnDefinition = "TEXT")
    private String preferencesParticulieres;
}
