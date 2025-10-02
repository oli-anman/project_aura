package com.project.aura.mapper;

import com.project.aura.dto.UtilisateurDTO;
import com.project.aura.entity.utilisateurs;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public abstract class UtilisateursMapper {

    public static UtilisateursMapper INSTANCE = Mappers.getMapper(UtilisateursMapper.class);

    public UtilisateurDTO toDTO(utilisateurs utilisateur) {
        if (utilisateur == null) {
            return null;
        }
        
        return UtilisateurDTO.builder()
                .id(utilisateur.getId())
                .username(utilisateur.getUsername())
                .email(utilisateur.getEmail())
//                .password(utilisateur.getPassword()) // Attention : en clair dans le DTO
                .role(utilisateur.getRole())
                .createdOn(utilisateur.getCreatedOn())
                .updatedOn(utilisateur.getUpdatedOn())
                .build();
    }

    public utilisateurs toEntity(UtilisateurDTO dto) {
        if (dto == null) {
            return null;
        }
        
        return utilisateurs.builder()
                .id(dto.getId())
                .username(dto.getUsername())
                .email(dto.getEmail())
//                .password(dto.getPassword()) // Le mot de passe doit être encodé avant d'être sauvegardé
                .role(dto.getRole())
                .createdOn(dto.getCreatedOn())
                .updatedOn(dto.getUpdatedOn())
                .build();
    }
}
