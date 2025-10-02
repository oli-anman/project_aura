package com.project.aura.mapper;

import com.project.aura.dto.AuditLogDTO;
import com.project.aura.entity.AuditLog;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface AuditLogMapper {

    AuditLogMapper INSTANCE = Mappers.getMapper(AuditLogMapper.class);

    AuditLogDTO toDTO(AuditLog auditLog);
    
    AuditLog toEntity(AuditLogDTO auditLogDTO);
}
