package com.project.aura.controller;


import com.project.aura.dto.CarteIdentiteDTO;
import com.project.aura.service.CartesIdsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cartes")
public class CartesIdsController {

    private final CartesIdsService cartesIdsService;

    public CartesIdsController(CartesIdsService cartesIdsService) {
        this.cartesIdsService = cartesIdsService;
    }

    @PostMapping
    public ResponseEntity<CarteIdentiteDTO> createCarte(@RequestBody CarteIdentiteDTO carte) {
        return ResponseEntity.ok(cartesIdsService.saveCarte(carte));
    }

    @GetMapping
    public ResponseEntity<List<CarteIdentiteDTO>> getAllCartes() {
        return ResponseEntity.ok(cartesIdsService.getAllCartes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarteIdentiteDTO> getCarteById(@PathVariable Long id) {
        return cartesIdsService.getCarteById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCarte(@PathVariable Long id) {
        cartesIdsService.deleteCarte(id);
        return ResponseEntity.noContent().build();
    }
}
