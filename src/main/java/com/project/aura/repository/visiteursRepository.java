package com.project.aura.repository;

import com.project.aura.entity.visiteurs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface visiteursRepository extends JpaRepository<visiteurs, Long> {
    
    /**
     * Find visitors by their full name (case-insensitive)
     */
    List<visiteurs> findByFullNameContainingIgnoreCase(String name);
    
    /**
     * Find visitors by their visit purpose
     */
    List<visiteurs> findByPurpose(String purpose);
    
    /**
     * Find visitors who visited between two dates
     */
    List<visiteurs> findByVisitDateBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * Find visitors by the ID of their associated identity card
     */
//    List<visiteurs> findBycartesIds(Long carteId);
      List<visiteurs> findByCartesIdsId(Long carteId);
    /**
     * Find visitors registered by a specific user
     */
    List<visiteurs> findByRegisteredBy_Id(Long userId);
    
    /**
     * Check if a visitor with the given full name exists
     */
    boolean existsByFullName(String fullName);
}
