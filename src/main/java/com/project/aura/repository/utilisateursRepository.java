package com.project.aura.repository;

import com.project.aura.entity.utilisateurs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface utilisateursRepository extends JpaRepository<utilisateurs, Long> {
    Optional<utilisateurs> findByUsername(String username);
    Optional<utilisateurs> findByEmail(String email);
}
