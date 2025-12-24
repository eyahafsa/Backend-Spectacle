package com.example.enicathge.demo.SpectacleBackend.Controllers;
import com.example.enicathge.demo.SpectacleBackend.DTO.ImageUploadResponse;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;

@RestController
@RequestMapping("/images")
public class ImageController {

    @GetMapping("/spectacles/{imageId}")
    public ResponseEntity<byte[]> getImage(@PathVariable("imageId") int id) throws IOException {
        try {
            Path imagePath = Paths.get("Images/Spectacle/Spectacle" + id + ".jpg");

            if (!Files.exists(imagePath)) {
                return ResponseEntity.notFound().build();
            }

            byte[] imageBytes = Files.readAllBytes(imagePath);
            return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(imageBytes);

        } catch (IOException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    @GetMapping("/artistes/{imageId}")
    public ResponseEntity<byte[]> getImageArt(@PathVariable("imageId") int id) throws IOException {
        try {
            Path imagePath = Paths.get("Images/Artiste/Artiste" + id + ".jpg");

            if (!Files.exists(imagePath)) {
                return ResponseEntity.notFound().build();
            }

            byte[] imageBytes = Files.readAllBytes(imagePath);
            return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(imageBytes);

        } catch (IOException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    @PostMapping("/upload/{imageId}")
    public ResponseEntity<ImageUploadResponse> uploadImage(@PathVariable("imageId") int id,
                                                           @RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body(new ImageUploadResponse("Le fichier est vide"));
            }

            Path directoryPath = Paths.get("Images");
            if (!Files.exists(directoryPath)) {
                Files.createDirectories(directoryPath);
            }

            Path imagePath = directoryPath.resolve("Spectacle" + id + ".jpg");

            Files.write(imagePath, file.getBytes());

            String imageUrl = "/Images/Spectacle" + id + ".jpg";

            ImageUploadResponse response = new ImageUploadResponse(imageUrl);
            return ResponseEntity.ok(response);

        } catch (IOException e) {
            return ResponseEntity.status(500).body(new ImageUploadResponse("Erreur lors de l'upload de l'image"));
        }
    }

}