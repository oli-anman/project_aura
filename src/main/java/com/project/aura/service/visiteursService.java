package com.project.aura.service;

import com.project.aura.dto.VisiteursDTO;
import com.project.aura.entity.visiteurs;
import com.project.aura.mapper.VisiteursMapper;
import com.project.aura.repository.visiteursRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class visiteursService {
    private final visiteursRepository visiteursRepository;
    private final VisiteursMapper visiteursMapper;

    public visiteursService(visiteursRepository visiteursRepository, VisiteursMapper visiteursMapper) {
        this.visiteursRepository = visiteursRepository;
        this.visiteursMapper = visiteursMapper;
    }

    public VisiteursDTO saveVisiteurs(VisiteursDTO visiteursDTO) {
        visiteurs visiteur = visiteursMapper.toEntity(visiteursDTO);
        visiteurs savedVisiteur = visiteursRepository.save(visiteur);
        return visiteursMapper.toDTO(savedVisiteur);
    }

    public List<VisiteursDTO> getAllVisiteurs() {
        return visiteursRepository.findAll().stream()
                .map(visiteursMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<VisiteursDTO> getVisiteursById(Long id) {
        return visiteursRepository.findById(id)
                .map(visiteursMapper::toDTO);
    }

    public VisiteursDTO updateVisiteurs(Long id, VisiteursDTO visiteursDTO) {
        return visiteursRepository.findById(id)
                .map(visiteur -> {
                    visiteurs updatedVisiteur = visiteursMapper.toEntity(visiteursDTO);
                    updatedVisiteur.setId(id);
                    return visiteursMapper.toDTO(visiteursRepository.save(updatedVisiteur));
                })
                .orElseThrow(() -> new RuntimeException("Visiteur not found with id: " + id));
    }

    public void deleteVisiteurs(Long id) {
        visiteursRepository.deleteById(id);
    }
}
