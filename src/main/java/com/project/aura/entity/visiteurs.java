package com.project.aura.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "visiteurs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class visiteurs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "carte_identite_id")
    private cartes_ids cartes_ids;

    @Column(nullable = false)
    private String purpose; // ex: visite, entretien, livraison
    private String fullName;
    private LocalDateTime visitDate;

    @ManyToOne
    @JoinColumn(name = "registered_by")
    private utilisateurs registeredBy;
    private LocalDateTime createdOn;
    private LocalDateTime updatedOn;
}
