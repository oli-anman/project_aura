package com.project.aura.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cartes_identites")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class cartes_ids {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String cardNumber;

    @Column(nullable = false, unique = true)
    private Long nationalNumberIdentity;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    private LocalDateTime dateOfBirth;

    private String address;
    private boolean male;
    private String nationality;
    private String placeOfBirth;
    private String activity;

    private LocalDateTime issuedOn;
    private LocalDateTime expiresOn;

    private LocalDateTime createdOn;
    private LocalDateTime updatedOn;
}
