package com.example.enicathge.demo.SpectacleBackend.Repositories;

import com.example.enicathge.demo.SpectacleBackend.Models.Artiste;
import com.example.enicathge.demo.SpectacleBackend.Models.Rubrique;
import com.example.enicathge.demo.SpectacleBackend.Models.Spectacle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RubriqueRepository extends JpaRepository<Rubrique, Long> {
    List<Rubrique> findBySpectacle(Spectacle spectacle);
    @Query("SELECT r.artiste FROM Rubrique r WHERE r.spectacle.id = :spectacleId")
    List<Artiste> findArtistesBySpectacleId(@Param("spectacleId") Long spectacleId);

}

