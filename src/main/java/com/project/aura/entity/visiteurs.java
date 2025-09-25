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

    private String fullName;
    private String idNumber; // Numéro de la carte
    private String purpose;  // Motif de la visite
    private String host;     // Personne visitée
    private LocalDateTime checkInTime;
}
