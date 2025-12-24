package com.example.enicathge.demo.SpectacleBackend.Controllers;

import com.example.enicathge.demo.SpectacleBackend.DTO.ClientDTO;
import com.example.enicathge.demo.SpectacleBackend.DTO.LoginRequest;
import com.example.enicathge.demo.SpectacleBackend.Models.Client;
import com.example.enicathge.demo.SpectacleBackend.Repositories.AdminRepository;
import com.example.enicathge.demo.SpectacleBackend.Repositories.ClientRepository;


import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class LoginController {
    @Autowired
    private ClientRepository studentRepo;
    @Autowired
    private AdminRepository adminRepo;


    @PostMapping("/")
    public ResponseEntity<Map<String, Object>> loginStudent(@Valid @RequestBody LoginRequest request) {
        return studentRepo.findByEmailAndMotDePasse(request.getEmail(), request.getPassword())
                .map(student -> {
                    Map<String, Object> response = new HashMap<>();
                    response.put("message", "Login success for Student");
                    response.put("id", student.getId_client());
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    Map<String, Object> errorResponse = new HashMap<>();
                    errorResponse.put("error", "Invalid credentials");
                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
                });
    }
    @PostMapping("/admin")
    public ResponseEntity<?> loginAdmin(@Valid @RequestBody LoginRequest request) {
        return adminRepo.findByEmailAndMotDePasse(request.getEmail(), request.getPassword())
                .map(student -> {
                    Map<String, String> response = new HashMap<>();
                    response.put("message", "Login success for Student");
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    Map<String, String> response = new HashMap<>();
                    response.put("error", "Invalid credentials");
                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
                });
    }
    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(@Valid @RequestBody ClientDTO clientDTO) {
        try {
            Client client = new Client();
            client.setNom(clientDTO.getNom());
            client.setPrenom(clientDTO.getPrenom());
            client.setEmail(clientDTO.getEmail());
            client.setMotDePasse(clientDTO.getMotDePasse());

            client.setDateNaissance(LocalDate.parse(clientDTO.getDateNaissance()));

            client.setSexe(clientDTO.getSexe());

            client.setTelephone(clientDTO.getTelephone());

            studentRepo.save(client);

            return ResponseEntity.ok("Inscription réussie !");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de l'inscription : " + e.getMessage());
        }
    }
}
