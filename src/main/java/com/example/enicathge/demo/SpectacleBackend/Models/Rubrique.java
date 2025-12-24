package com.example.enicathge.demo.SpectacleBackend.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "rubrique")
public class Rubrique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRub")
    private Integer idRub;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idSpec", nullable = false)
    private Spectacle spectacle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idArt", nullable = false)
    private Artiste artiste;

    @Column(name = "H_debutR", nullable = false)
    private Double heureDebutRubrique;

    @Column(name = "dureeRub", nullable = false)
    private Double dureeRubrique;

    @Column(name = "type", length = 10)
    private String type;

    // Constructeur vide
    public Rubrique() {}

    // Getters et Setters
    public Integer getIdRub() {
        return idRub;
    }

    public void setIdRub(Integer idRub) {
        this.idRub = idRub;
    }

    public Spectacle getSpectacle() {
        return spectacle;
    }

    public void setSpectacle(Spectacle spectacle) {
        this.spectacle = spectacle;
    }

    public Artiste getArtiste() {
        return artiste;
    }

    public void setArtiste(Artiste artiste) {
        this.artiste = artiste;
    }

    public Double getHeureDebutRubrique() {
        return heureDebutRubrique;
    }

    public void setHeureDebutRubrique(Double heureDebutRubrique) {
        this.heureDebutRubrique = heureDebutRubrique;
    }

    public Double getDureeRubrique() {
        return dureeRubrique;
    }

    public void setDureeRubrique(Double dureeRubrique) {
        this.dureeRubrique = dureeRubrique;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    // toString (optionnel mais utile pour le debug)
    @Override
    public String toString() {
        return "Rubrique{" +
                "idRub=" + idRub +
                ", heureDebutRubrique=" + heureDebutRubrique +
                ", dureeRubrique=" + dureeRubrique +
                ", type='" + type + '\'' +
                '}';
    }
}

