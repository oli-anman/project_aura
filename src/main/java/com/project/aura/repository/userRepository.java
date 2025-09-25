package com.project.aura.repository;


import com.project.aura.entity.utilisateurs;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface userRepository extends JpaRepository<utilisateurs, Long> {
    Optional<utilisateurs> findByEmail(String email);
}
