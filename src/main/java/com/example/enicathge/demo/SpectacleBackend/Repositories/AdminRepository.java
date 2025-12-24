package com.example.enicathge.demo.SpectacleBackend.Repositories;

import com.example.enicathge.demo.SpectacleBackend.Models.Admin;
import com.example.enicathge.demo.SpectacleBackend.Models.Client;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    Optional<Admin> findByEmailAndMotDePasse(String email, String motDePasse);
}
