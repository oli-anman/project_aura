package com.project.aura.repository;

import com.project.aura.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    
    /**
     * Find all audit logs for a specific entity
     * @param entityName The name of the entity (e.g., "utilisateurs", "visiteurs")
     * @param entityId The ID of the entity
     * @return List of audit logs matching the criteria
     */
    List<AuditLog> findByEntityNameAndEntityId(String entityName, Long entityId);
    
    /**
     * Find all audit logs for a specific action
     * @param action The action performed (e.g., "CREATE", "UPDATE", "DELETE")
     * @return List of audit logs for the specified action
     */
    List<AuditLog> findByAction(String action);
    
    /**
     * Find all audit logs performed by a specific user
     * @param performedBy Username of the user who performed the action
     * @return List of audit logs performed by the specified user
     */
    List<AuditLog> findByPerformedBy(String performedBy);
}
