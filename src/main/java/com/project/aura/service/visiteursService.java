package com.project.aura.service;

import com.project.aura.entity.visiteurs;
import com.project.aura.repository.visiteursRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class visiteursService {
    private final visiteursRepository visiteursRepository;

    public visiteursService(visiteursRepository visiteursRepository) {
        this.visiteursRepository = visiteursRepository;
    }

    public visiteurs saveVisiteurs(visiteurs visiteurs) {
        return visiteursRepository.save(visiteurs);
    }

    public List<visiteurs> getAllvisiteurs() {
        return visiteursRepository.findAll();
    }

    public Optional<visiteurs> getVisiteursById(Long id) {
        return visiteursRepository.findById(id);
    }

    public void deleteVisiteurs(Long id) {
        visiteursRepository.deleteById(id);
    }
}
