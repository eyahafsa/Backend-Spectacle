package com.example.enicathge.demo.SpectacleBackend.Repositories;

import com.example.enicathge.demo.SpectacleBackend.Models.Artiste;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArtisteRepository extends JpaRepository<Artiste, Long> {
    @Query("SELECT a FROM Artiste a JOIN Rubrique r ON r.artiste.idArt = a.idArt WHERE r.spectacle.id = :spectacleId")
    List<Artiste> findArtistesBySpectacleId(@Param("spectacleId") Long spectacleId);

}
