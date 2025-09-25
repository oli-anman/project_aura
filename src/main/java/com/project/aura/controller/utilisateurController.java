package com.project.aura.controller;

import com.project.aura.entity.utilisateurs;
import com.project.aura.service.utilisateursService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
public class utilisateurController {

    private final utilisateursService utilisateursService;

    public utilisateurController(utilisateursService utilisateursService) {
        this.utilisateursService = utilisateursService;
    }

    @PostMapping
    public ResponseEntity<utilisateurs> createUtilisateur(@RequestBody utilisateurs utilisateur) {
        return ResponseEntity.ok(utilisateursService.saveUtilisateur(utilisateur));
    }

    @GetMapping
    public ResponseEntity<List<utilisateurs>> getAllUtilisateurs() {
        return ResponseEntity.ok(utilisateursService.getAllUtilisateurs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<utilisateurs> getUtilisateurById(@PathVariable Long id) {
        return utilisateursService.getUtilisateurById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUtilisateur(@PathVariable Long id) {
        utilisateursService.deleteUtilisateur(id);
        return ResponseEntity.noContent().build();
    }
}
