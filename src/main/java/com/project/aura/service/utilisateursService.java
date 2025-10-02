package com.project.aura.service;

import com.project.aura.dto.UtilisateurDTO;
import com.project.aura.entity.utilisateurs;
import com.project.aura.mapper.UtilisateursMapper;
import com.project.aura.repository.utilisateursRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class utilisateursService {

    private final utilisateursRepository utilisateursRepository;
    private final UtilisateursMapper utilisateursMapper;

    public UtilisateurDTO saveUtilisateur(UtilisateurDTO utilisateurDTO, String rawPassword) {
        utilisateurs utilisateur = utilisateursMapper.toEntity(utilisateurDTO);
        utilisateur.setCreatedOn(LocalDateTime.now());
        utilisateur.setUpdatedOn(LocalDateTime.now());

        if (rawPassword == null || rawPassword.isEmpty()) {
            throw new IllegalArgumentException("Password must be provided");
        }
        // Stockage en clair, uniquement temporaire et à éviter en production
        utilisateur.setPassword(rawPassword);

        return utilisateursMapper.toDTO(utilisateursRepository.save(utilisateur));
    }


    public List<UtilisateurDTO> getAllUtilisateurs() {
        return utilisateursRepository.findAll().stream()
                .map(utilisateursMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<UtilisateurDTO> getUtilisateurById(Long id) {
        return utilisateursRepository.findById(id)
                .map(utilisateursMapper::toDTO);
    }

    public UtilisateurDTO updateUtilisateur(Long id, UtilisateurDTO utilisateurDTO, String newPassword) {
        return utilisateursRepository.findById(id)
                .map(existingUser -> {
                    utilisateurs updatedUser = utilisateursMapper.toEntity(utilisateurDTO);
                    updatedUser.setId(id);
                    updatedUser.setUpdatedOn(LocalDateTime.now());
                    updatedUser.setCreatedOn(existingUser.getCreatedOn());

                    if (newPassword != null && !newPassword.isEmpty()) {
                        updatedUser.setPassword(newPassword);
                    } else {
                        updatedUser.setPassword(existingUser.getPassword());
                    }

                    return utilisateursMapper.toDTO(utilisateursRepository.save(updatedUser));
                })
                .orElseThrow(() -> new RuntimeException("Utilisateur not found with id: " + id));
    }


    public void deleteUtilisateur(Long id) {
        utilisateursRepository.deleteById(id);
    }

    public Optional<UtilisateurDTO> getByUsername(String username) {
        return utilisateursRepository.findByUsername(username)
                .map(utilisateursMapper::toDTO);
    }

    public Optional<UtilisateurDTO> getByEmail(String email) {
        return utilisateursRepository.findByEmail(email)
                .map(utilisateursMapper::toDTO);
    }
}
