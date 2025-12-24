package com.example.enicathge.demo.SpectacleBackend.Controllers;


import com.example.enicathge.demo.SpectacleBackend.DTO.LieuDTO;
import com.example.enicathge.demo.SpectacleBackend.Models.Lieu;
import com.example.enicathge.demo.SpectacleBackend.Repositories.LieuRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lieux")
public class LieuController {


    @Autowired
    private LieuRepository lieuRepository;

    @GetMapping
    public List<Lieu> getAllLieux() {
        return lieuRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<LieuDTO> createLieu(@Valid @RequestBody LieuDTO lieuDTO) {
        // Convertir le DTO en entité
        Lieu nouveauLieu = lieuDTO.toEntity();

        // Sauvegarder l'entité dans la base de données
        Lieu savedLieu = lieuRepository.save(nouveauLieu);

        // Convertir l'entité sauvegardée en DTO
        LieuDTO savedLieuDTO = new LieuDTO(savedLieu);

        // Retourner le DTO avec le statut CREATED
        return ResponseEntity.status(HttpStatus.CREATED).body(savedLieuDTO);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Lieu> getLieuById(@PathVariable Long id) {
        return lieuRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
