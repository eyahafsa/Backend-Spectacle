package com.example.enicathge.demo.SpectacleBackend.Repositories;

import com.example.enicathge.demo.SpectacleBackend.Models.Lieu;
import com.example.enicathge.demo.SpectacleBackend.Models.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LieuRepository extends JpaRepository<Lieu, Long> {
}
