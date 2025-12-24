package com.example.enicathge.demo.SpectacleBackend.Models;

import com.example.enicathge.demo.SpectacleBackend.DTO.LieuDTO;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "spectacle")
public class Spectacle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_spec")
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(name = "dateS", nullable = false)
    private LocalDate date;

    @Column(name = "h_debut", nullable = false)
    private Double heureDebut;

    @Column(name = "dureeS", nullable = false)
    private Double duree;

    @Column(name = "nbrSpectateur", nullable = false)
    private Integer nombreSpectateurs;

    @Column(name = "path", nullable = true)
    private String imagePath;
    @Column(name = "prix", nullable = false)
    private Float prix;

    @Column(name = "rating", nullable = false)
    private Float rating = 0.0f;

    @Column(name = "review_count", nullable = false)
    private Integer reviewCount = 0;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "website_url")
    private String websiteUrl;

    @Column(name = "places_disponibles", nullable = false)
    private Integer placesDisponibles;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lieu_id",nullable = false)
    @JsonBackReference
    private Lieu lieu;

    @ManyToMany
    @JoinTable(
            name = "spectacle_artiste",
            joinColumns = @JoinColumn(name = "spectacle_id"),
            inverseJoinColumns = @JoinColumn(name = "artiste_id")
    )
    private Set<Artiste> artistes;

    public Spectacle() {}

    public Spectacle(String titre, LocalDate date, Double heureDebut,
                     Double duree, Integer nombreSpectateurs, String imagePath , Float prix , Float rating , Integer reviewCount , String description , String websiteUrl, Integer placesDisponibles , Set<Artiste> artistes) {
        this.titre = titre;
        this.date = date;
        this.heureDebut = heureDebut;
        this.duree = duree;
        this.nombreSpectateurs = nombreSpectateurs;
        this.imagePath = imagePath;
        this.prix = prix;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.description = description;
        this.websiteUrl = websiteUrl;
        this.placesDisponibles = placesDisponibles;
        this.artistes = artistes;
    }

    public Long getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public LocalDate getDate() {
        return date;
    }

    public Double getHeureDebut() {
        return heureDebut;
    }

    public Double getDuree() {
        return duree;
    }

    public Integer getNombreSpectateurs() {
        return nombreSpectateurs;
    }

    public String getImagePath() {
        return imagePath;
    }

    public String getImageUrl() {
        return imagePath != null ?
                ServletUriComponentsBuilder.fromCurrentContextPath()
                        .path("/uploads/")
                        .path(imagePath)
                        .toUriString() :
                null;
    }

    public Lieu getLieu() {
        return lieu;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setHeureDebut(Double heureDebut) {
        this.heureDebut = heureDebut;
    }
    public void updateFrom(Spectacle source) {
        this.titre = source.getTitre();
        this.date = source.getDate();
        this.heureDebut = source.getHeureDebut();
        this.duree = source.getDuree();
        this.nombreSpectateurs = source.getNombreSpectateurs();
        this.lieu = source.getLieu();
    }

    public void setDuree(Double duree) {
        this.duree = duree;
    }

    public void setNombreSpectateurs(Integer nombreSpectateurs) {
        this.nombreSpectateurs = nombreSpectateurs;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public void setLieu(Lieu lieu) {
        this.lieu = lieu;
    }

    @Override
    public String toString() {
        return "Spectacle{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", date=" + date +
                '}';
    }
    public Float getPrix() {
        return prix;
    }

    public void setPrix(Float prix) {
        this.prix = prix;
    }

    public Float getRating() {
        return rating;
    }

    public void setRating(Float rating) {
        this.rating = rating;
    }

    public Integer getReviewCount() {
        return reviewCount;
    }

    public void setReviewCount(Integer reviewCount) {
        this.reviewCount = reviewCount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getWebsiteUrl() {
        return websiteUrl;
    }

    public void setWebsiteUrl(String websiteUrl) {
        this.websiteUrl = websiteUrl;
    }

    public Integer getPlacesDisponibles() {
        return placesDisponibles;
    }

    public void setPlacesDisponibles(Integer placesDisponibles) {
        this.placesDisponibles = placesDisponibles;
    }

    public void setLieu(LieuDTO lieu) {
        this.lieu = new Lieu (lieu.getIdLieu(),lieu.getNomLieu(),lieu.getAdresse(),lieu.getCapacite());
    }

    public Set<Artiste> getArtistes() {
        return this.artistes;
    }
    public void setArtiste( Set<Artiste> artiste ) {
        this.artistes = artiste;
    }
}
