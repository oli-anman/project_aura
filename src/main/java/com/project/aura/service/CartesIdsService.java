package com.project.aura.service;

import com.project.aura.dto.CarteIdentiteDTO;
import com.project.aura.entity.cartesIds;
import com.project.aura.repository.CartesIdsRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CartesIdsService {

    private final CartesIdsRepository cartes_idsRepository;

    public CartesIdsService(CartesIdsRepository cartes_idsRepository) {
        this.cartes_idsRepository = cartes_idsRepository;
    }

    public CarteIdentiteDTO saveCarte(CarteIdentiteDTO carteDto) {
        cartesIds carte = convertToEntity(carteDto);
        carte.setCreatedOn(LocalDateTime.now());
        carte.setUpdatedOn(LocalDateTime.now());
        cartesIds savedCarte = cartes_idsRepository.save(carte);
        return convertToDto(savedCarte);
    }

    public List<CarteIdentiteDTO> getAllCartes() {
        return cartes_idsRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<CarteIdentiteDTO> getCarteById(Long id) {
        return cartes_idsRepository.findById(id)
                .map(this::convertToDto);
    }

    public void deleteCarte(Long id) {
        cartes_idsRepository.deleteById(id);
    }

    private cartesIds convertToEntity(CarteIdentiteDTO dto) {
        return cartesIds.builder()
                .id(dto.getId())
                .cardNumber(dto.getCardNumber())
                .nationalNumberIdentity(dto.getNationalNumberIdentity())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .dateOfBirth(dto.getDateOfBirth())
                .address(dto.getAddress())
                .male(dto.isMale())
                .nationality(dto.getNationality())
                .placeOfBirth(dto.getPlaceOfBirth())
                .activity(dto.getActivity())
                .issuedOn(dto.getIssuedOn())
                .expiresOn(dto.getExpiresOn())
                .build();
    }

    private CarteIdentiteDTO convertToDto(cartesIds carte) {
        return CarteIdentiteDTO.builder()
                .id(carte.getId())
                .cardNumber(carte.getCardNumber())
                .nationalNumberIdentity(carte.getNationalNumberIdentity())
                .firstName(carte.getFirstName())
                .lastName(carte.getLastName())
                .dateOfBirth(carte.getDateOfBirth())
                .address(carte.getAddress())
                .male(carte.isMale())
                .nationality(carte.getNationality())
                .placeOfBirth(carte.getPlaceOfBirth())
                .activity(carte.getActivity())
                .issuedOn(carte.getIssuedOn())
                .expiresOn(carte.getExpiresOn())
                .build();
    }
}
