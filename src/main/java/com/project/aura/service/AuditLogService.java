package com.project.aura.service;

import com.project.aura.dto.AuditLogDTO;
import com.project.aura.entity.AuditLog;
import com.project.aura.mapper.AuditLogMapper;
import com.project.aura.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;
    private final AuditLogMapper auditLogMapper;

    public List<AuditLogDTO> getAllAuditLogs() {
        return auditLogRepository.findAll().stream()
                .map(auditLogMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<AuditLogDTO> getAuditLogById(Long id) {
        return auditLogRepository.findById(id)
                .map(auditLogMapper::toDTO);
    }

    public List<AuditLogDTO> getAuditLogsByEntity(String entityName, Long entityId) {
        return auditLogRepository.findByEntityNameAndEntityId(entityName, entityId).stream()
                .map(auditLogMapper::toDTO)
                .collect(Collectors.toList());
    }

    public AuditLogDTO createAuditLog(AuditLogDTO auditLogDTO) {
        AuditLog auditLog = auditLogMapper.toEntity(auditLogDTO);
        return auditLogMapper.toDTO(auditLogRepository.save(auditLog));
    }
}
