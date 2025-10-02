package com.project.aura.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisiteursDTO {
    private Long id;
    private String purpose;
    private String fullName;
    private LocalDateTime visitDate;

    private Long carteIdentiteId; // référence à la carte d’identité
    private Long registeredById;  // référence à l’utilisateur
}
