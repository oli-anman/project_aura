package com.project.aura.controller;

import com.project.aura.dto.UtilisateurDTO;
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
    public ResponseEntity<UtilisateurDTO> createUtilisateur(
            @RequestBody UtilisateurDTO utilisateurDTO,
            @RequestParam(required = true) String password) {
        return ResponseEntity.ok(utilisateursService.saveUtilisateur(utilisateurDTO, password));
    }

    @GetMapping
    public ResponseEntity<List<UtilisateurDTO>> getAllUtilisateurs() {
        return ResponseEntity.ok(utilisateursService.getAllUtilisateurs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> getUtilisateurById(@PathVariable Long id) {
        return utilisateursService.getUtilisateurById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> updateUtilisateur(
            @PathVariable Long id,
            @RequestBody UtilisateurDTO utilisateurDTO,
            @RequestParam(required = false) String password) {
        return ResponseEntity.ok(utilisateursService.updateUtilisateur(id, utilisateurDTO, password));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUtilisateur(@PathVariable Long id) {
        utilisateursService.deleteUtilisateur(id);
        return ResponseEntity.noContent().build();
    }
}