package com.isimtourrist.apigestionregions.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "regions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Region {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String codeRegion;          // Ex: BKO, Tbt

    @Column(nullable = false, length = 100)
    private String nom;                 // Ex: Bamako, Tombouctou

    private String activiteDominante;   // Ex: Agriculture, Tourisme, Mines
    private Double superficie;          // En km²
    private Long population;            // Nombre d'habitants
    private Integer anneePopulation;    // Année du recensement
    private String langueMajoritaire;   // Ex: Bambara, Peulh, Soninké, Sonrhai

    // Une région appartient à un seul pays
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pays_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Pays pays;
}