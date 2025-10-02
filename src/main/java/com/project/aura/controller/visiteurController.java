package com.project.aura.controller;

import com.project.aura.dto.VisiteursDTO;
import com.project.aura.service.visiteursService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visiteurs")
public class visiteurController {

    private final visiteursService visiteursService;

    public visiteurController(visiteursService visiteursService) {
        this.visiteursService = visiteursService;
    }

    @PostMapping
    public ResponseEntity<VisiteursDTO> createVisiteur(@RequestBody VisiteursDTO visiteursDTO) {
        return ResponseEntity.ok(visiteursService.saveVisiteurs(visiteursDTO));
    }

    @GetMapping
    public ResponseEntity<List<VisiteursDTO>> getAllVisiteurs() {
        return ResponseEntity.ok(visiteursService.getAllVisiteurs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VisiteursDTO> getVisiteurById(@PathVariable Long id) {
        return visiteursService.getVisiteursById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<VisiteursDTO> updateVisiteur(
            @PathVariable Long id,
            @RequestBody VisiteursDTO visiteursDTO) {
        return ResponseEntity.ok(visiteursService.updateVisiteurs(id, visiteursDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVisiteur(@PathVariable Long id) {
        visiteursService.deleteVisiteurs(id);
        return ResponseEntity.noContent().build();
    }
}
    // =============================
    // Exemple : chercher par nom (optionnel)
    // =============================
    // @GetMapping("/search")
    // public ResponseEntity<List<Visiteur>> getVisiteurByNom(@RequestParam String nom) {
    //     List<Visiteur> result = visiteursService.getVisiteursByNom(nom);
    //     return ResponseEntity.ok(result);
    // }


