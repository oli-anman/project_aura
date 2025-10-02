package com.project.aura.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UtilisateurDTO {
    private Long id;
    private String username;
    private String email;
    private String role; // pas de password ici ⚠️
    private LocalDateTime createdOn;
    private LocalDateTime updatedOn;
}
