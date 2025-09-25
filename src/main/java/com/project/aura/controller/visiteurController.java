package com.project.aura.controller;

import com.project.aura.entity.visiteurs;
import com.project.aura.service.visiteursService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visiteurs")
public class visiteurController {

    private final visiteursService visiteursService;

    // Injection du service via constructeur
    public visiteurController(visiteursService visiteursService) {
        this.visiteursService = visiteursService;
    }

    // =============================
    // Créer un visiteur
    // =============================
    @PostMapping
    public ResponseEntity<visiteurs> createVisiteur(@RequestBody visiteurs visiteur) {
        visiteurs saved = visiteursService.saveVisiteurs(visiteur);
        return ResponseEntity.ok(saved);
    }

    // =============================
    // Lister tous les visiteurs
    // =============================
    @GetMapping
    public ResponseEntity<List<visiteurs>> getAllVisiteurs() {
        List<visiteurs> visiteurs = visiteursService.getAllvisiteurs();
        return ResponseEntity.ok(visiteurs);
    }

    // =============================
    // Chercher un visiteur par ID
    // =============================
    @GetMapping("/{id}")
    public ResponseEntity<visiteurs> getVisiteurById(@PathVariable Long id) {
        return visiteursService.getVisiteursById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // =============================
    // Supprimer un visiteur
    // =============================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVisiteur(@PathVariable Long id) {
        visiteursService.deleteVisiteurs(id);
        return ResponseEntity.noContent().build();
    }

    // =============================
    // Exemple : chercher par nom (optionnel)
    // =============================
    // @GetMapping("/search")
    // public ResponseEntity<List<Visiteur>> getVisiteurByNom(@RequestParam String nom) {
    //     List<Visiteur> result = visiteursService.getVisiteursByNom(nom);
    //     return ResponseEntity.ok(result);
    // }
}

