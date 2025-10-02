package com.project.aura.mapper;

import com.project.aura.dto.VisiteursDTO;
import com.project.aura.entity.visiteurs;
import com.project.aura.entity.cartesIds;
import com.project.aura.entity.utilisateurs;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public abstract class VisiteursMapper {

    public static VisiteursMapper INSTANCE = Mappers.getMapper(VisiteursMapper.class);

    public VisiteursDTO toDTO(visiteurs visiteurs) {
        if (visiteurs == null) {
            return null;
        }
        
        VisiteursDTO dto = new VisiteursDTO();
        dto.setId(visiteurs.getId());
        dto.setCarteIdentiteId(visiteurs.getCartesIds() != null ? visiteurs.getCartesIds().getId() : null);
        dto.setRegisteredById(visiteurs.getRegisteredBy() != null ? visiteurs.getRegisteredBy().getId() : null);
        dto.setPurpose(visiteurs.getPurpose());
        dto.setFullName(visiteurs.getFullName());
        dto.setVisitDate(visiteurs.getVisitDate());
        
        return dto;
    }

    public visiteurs toEntity(VisiteursDTO dto) {
        if (dto == null) {
            return null;
        }
        
        visiteurs entity = new visiteurs();
        entity.setId(dto.getId());
        
        if (dto.getCarteIdentiteId() != null) {
            cartesIds carte = new cartesIds();
            carte.setId(dto.getCarteIdentiteId());
            entity.setCartesIds(carte);
        }
        
        if (dto.getRegisteredById() != null) {
            utilisateurs user = new utilisateurs();
            user.setId(dto.getRegisteredById());
            entity.setRegisteredBy(user);
        }
        
        entity.setPurpose(dto.getPurpose());
        entity.setFullName(dto.getFullName());
        entity.setVisitDate(dto.getVisitDate());
        
        return entity;
    }
}
