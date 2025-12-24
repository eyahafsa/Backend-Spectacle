package com.example.enicathge.demo.SpectacleBackend.Controllers;



import com.example.enicathge.demo.SpectacleBackend.DTO.ArtisteDTO;
import com.example.enicathge.demo.SpectacleBackend.DTO.SpectacleDTO;
import com.example.enicathge.demo.SpectacleBackend.Models.Artiste;
import com.example.enicathge.demo.SpectacleBackend.Models.Rubrique;
import com.example.enicathge.demo.SpectacleBackend.Models.Spectacle;
import com.example.enicathge.demo.SpectacleBackend.Repositories.RubriqueRepository;
import com.example.enicathge.demo.SpectacleBackend.Repositories.SpectacleRepository;
import com.example.enicathge.demo.SpectacleBackend.SpectacleNotFoundException;
import com.example.enicathge.demo.SpectacleBackend.Services.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/spectacles")
public class SpectacleController {

    @Autowired
    private SpectacleRepository spectacleRepository;

    @Autowired
    private FileStorageService fileStorageService;
    @Autowired
    private RubriqueRepository rubriqueRepository;

    @GetMapping
    public ResponseEntity<List<SpectacleDTO>> getAllSpectacles() {
        try {
            List<Spectacle> spectacles = spectacleRepository.findAll();

            if (spectacles.isEmpty()) {
                return ResponseEntity.noContent().build(); // Code 204 No Content
            }

            List<SpectacleDTO> spectacleDTOs = spectacles.stream()
                    .map(spectacle -> {
                        SpectacleDTO dto = new SpectacleDTO(spectacle);

                        List<Artiste> artistes = rubriqueRepository.findArtistesBySpectacleId(spectacle.getId());
                        List<ArtisteDTO> artisteDTOs = artistes.stream()
                                .map(ArtisteDTO::new)
                                .collect(Collectors.toList());
                        dto.setArtistes(artisteDTOs);

                        if (spectacle.getImagePath() != null && !spectacle.getImagePath().isEmpty()) {
                            dto.setImageUrl(buildImageUrl(spectacle.getImagePath()));
                        }

                        return dto;
                    })
                    .collect(Collectors.toList());

            return ResponseEntity.ok(spectacleDTOs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(null);
        }
    }


    @GetMapping("/{id}")
    public ResponseEntity<SpectacleDTO> getSpectacleById(@PathVariable Long id) {
        Spectacle spectacle = spectacleRepository.findById(id)
                .orElseThrow(() -> new SpectacleNotFoundException(id));

        SpectacleDTO dto = new SpectacleDTO(spectacle);

        List<Artiste> artistes = rubriqueRepository.findArtistesBySpectacleId(spectacle.getId());
        List<ArtisteDTO> artisteDTOs = artistes.stream()
                .map(ArtisteDTO::new)
                .collect(Collectors.toList());
        dto.setArtistes(artisteDTOs);

        if (spectacle.getImagePath() != null) {
            dto.setImageUrl(buildImageUrl(spectacle.getImagePath()));
        }

        return ResponseEntity.ok(dto);
    }



    @PostMapping
    public ResponseEntity<SpectacleDTO> createSpectacle(@RequestBody SpectacleDTO spectacleDTO) {

        Spectacle spectacle = spectacleDTO.toEntity();
        Spectacle savedSpectacle = spectacleRepository.save(spectacle);
        return ResponseEntity.status(HttpStatus.CREATED).body(new SpectacleDTO(savedSpectacle));



    }

    @PutMapping("/{id}")
    public ResponseEntity<SpectacleDTO> updateSpectacle(
            @PathVariable Long id,
            @RequestBody Spectacle updatedSpectacle) {

        Spectacle spectacle = spectacleRepository.findById(id)
                .orElseThrow(() -> new SpectacleNotFoundException(id));

        spectacle.updateFrom(updatedSpectacle);
        Spectacle savedSpectacle = spectacleRepository.save(spectacle);

        return ResponseEntity.ok(new SpectacleDTO(savedSpectacle));
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSpectacle(@PathVariable Long id) {
        Spectacle spectacle = spectacleRepository.findById(id)
                .orElseThrow(() -> new SpectacleNotFoundException(id));
        spectacleRepository.delete(spectacle);
    }

    @PostMapping("/{id}/image")
    public ResponseEntity<String> uploadImage(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {

        try {
            Spectacle spectacle = spectacleRepository.findById(id)
                    .orElseThrow(() -> new SpectacleNotFoundException(id));

            String fileName = fileStorageService.storeFile(file);
            spectacle.setImagePath(fileName);
            spectacleRepository.save(spectacle);

            return ResponseEntity.ok(buildImageUrl(fileName));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Could not upload image: " + e.getMessage());
        }
    }
    @PatchMapping("/spectacles/{id}/updatePlaces")
    public ResponseEntity<Spectacle> updatePlacesDisponibles(
            @PathVariable Long id,
            @RequestParam int placesDisponibles
    ) {
        return spectacleRepository.findById(id)
                .map(spectacle -> {
                    spectacle.setPlacesDisponibles(placesDisponibles);
                    spectacleRepository.save(spectacle);
                    return ResponseEntity.ok(spectacle);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }



    private String buildImageUrl(String imagePath) {
        return ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/uploads/")
                .path(imagePath)
                .toUriString();
    }
}


