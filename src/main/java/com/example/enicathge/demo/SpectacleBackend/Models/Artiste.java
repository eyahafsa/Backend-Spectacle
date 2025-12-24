package com.example.enicathge.demo.SpectacleBackend.Models;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "artiste")
public class Artiste {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idArt")
    private Integer idArt;

    @Column(name = "NomArt", nullable = false, length = 30)
    private String nomArt;

    @Column(name = "PrenomArt", nullable = false, length = 30)
    private String prenomArt;

    @Column(name = "specialite", length = 255)
    private String specialite;

    @ManyToMany(mappedBy = "artistes")
    private Set<Spectacle> spectacles;

    // Constructeurs
    public Artiste() {
    }

    public Artiste(String nomArt, String prenomArt) {
        this.nomArt = nomArt;
        this.prenomArt = prenomArt;
    }

    // Getters et setters
    public Integer getIdArt() {
        return idArt;
    }

    public void setIdArt(Integer idArt) {
        this.idArt = idArt;
    }

    public String getNomArt() {
        return nomArt;
    }

    public void setNomArt(String nomArt) {
        this.nomArt = nomArt;
    }

    public String getPrenomArt() {
        return prenomArt;
    }

    public void setPrenomArt(String prenomArt) {
        this.prenomArt = prenomArt;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }


    public Set<Spectacle> getSpectacles() {
        return spectacles;
    }

    public void setSpectacles(Set<Spectacle> spectacles) {
        this.spectacles = spectacles;
    }

    // Méthodes utilitaires
    public void addSpectacle(Spectacle spectacle) {
        this.spectacles.add(spectacle);
        spectacle.getArtistes().add(this);
    }

    public void removeSpectacle(Spectacle spectacle) {
        this.spectacles.remove(spectacle);
        spectacle.getArtistes().remove(this);
    }

    @Override
    public String toString() {
        return "Artiste{" +
                "idArt=" + idArt +
                ", nomArt='" + nomArt + '\'' +
                ", prenomArt='" + prenomArt + '\'' +
                '}';
    }
}