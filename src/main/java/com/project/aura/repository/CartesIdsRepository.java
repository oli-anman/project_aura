package com.project.aura.repository;

import com.project.aura.entity.cartesIds;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartesIdsRepository extends JpaRepository<cartesIds, Long> {
    Optional<cartesIds> findByCardNumber(String cardNumber);
    Optional<cartesIds> findByNationalNumberIdentity(Long nationalNumberIdentity);
}
