package com.example.enicathge.demo.SpectacleBackend.Models;

import com.example.enicathge.demo.SpectacleBackend.DTO.LieuDTO;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;


@Entity
@Table(name = "lieu")
public class Lieu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_lieu")
    private Long id;

    @Column(name = "nom_lieu", nullable = false)
    private String nomLieu;

    @Column(name = "adresse", nullable = false)
    private String adresse;

    @Column(name = "capacite", nullable = false)
    private Integer capacite;

    // Constructeurs
    public Lieu() {}

    public Lieu(Long id ,String nomLieu, String adresse, Integer capacite) {
        this.nomLieu = nomLieu;
        this.adresse = adresse;
        this.capacite = capacite;
        this.id = id;
    }

    // Getters et Setters complets
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomLieu() {
        return nomLieu;
    }

    public void setNomLieu(String nomLieu) {
        this.nomLieu = nomLieu;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public Integer getCapacite() {
        return capacite;
    }

    public void setCapacite(Integer capacite) {
        this.capacite = capacite;
    }
}