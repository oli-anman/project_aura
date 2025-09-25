package com.project.aura.service;

import com.project.aura.entity.utilisateurs;
import com.project.aura.repository.utilisateursRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class utilisateursService {

    private final utilisateursRepository utilisateursRepository;

    public utilisateursService(utilisateursRepository utilisateursRepository) {
        this.utilisateursRepository = utilisateursRepository;
    }

    public utilisateurs saveUtilisateur(utilisateurs utilisateur) {
        utilisateur.setCreatedOn(LocalDateTime.now());
        utilisateur.setUpdatedOn(LocalDateTime.now());
        return utilisateursRepository.save(utilisateur);
    }

    public List<utilisateurs> getAllUtilisateurs() {
        return utilisateursRepository.findAll();
    }

    public Optional<utilisateurs> getUtilisateurById(Long id) {
        return utilisateursRepository.findById(id);
    }

    public void deleteUtilisateur(Long id) {
        utilisateursRepository.deleteById(id);
    }

    public Optional<utilisateurs> getByUsername(String username) {
        return utilisateursRepository.findByUsername(username);
    }

    public Optional<utilisateurs> getByEmail(String email) {
        return utilisateursRepository.findByEmail(email);
    }
}
