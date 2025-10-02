package com.project.aura.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public  class CarteIdentiteDTO {
    private Long id;
    private String cardNumber;
    private Long nationalNumberIdentity;
    private String firstName;
    private String lastName;
    private LocalDateTime dateOfBirth;
    private String address;
    private boolean male;  // true = homme, false = femme
    private String nationality;
    private String placeOfBirth;
    private String activity;
    private LocalDateTime issuedOn;
    private LocalDateTime expiresOn;
}
