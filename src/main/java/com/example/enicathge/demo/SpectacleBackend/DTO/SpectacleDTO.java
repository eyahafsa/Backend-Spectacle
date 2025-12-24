package com.example.enicathge.demo.SpectacleBackend.DTO;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import com.example.enicathge.demo.SpectacleBackend.Models.Spectacle;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

public class SpectacleDTO {
    @JsonProperty("id")
    private Long id;

    @JsonProperty("titre")
    private String titre;

    @JsonProperty("date")
    private LocalDate date;

    @JsonProperty("heureDebut")
    private Double heureDebut;

    @JsonProperty("dureeMinutes")
    private Double dureeMinutes;

    @JsonProperty("nombreSpectateurs")
    private Integer nombreSpectateurs;

    @JsonProperty("imageUrl")
    private String imageUrl;

    @JsonProperty("prix")
    private Float prix;

    @JsonProperty("rating")
    private Float rating;

    @JsonProperty("reviewCount")
    private Integer reviewCount;

    @JsonProperty("description")
    private String description;

    @JsonProperty("websiteUrl")
    private String websiteUrl;

    @JsonProperty("placesDisponibles")
    private Integer placesDisponibles;

    @JsonProperty("lieu")
    private LieuDTO lieu;

    private List<ArtisteDTO> artistes;
    public SpectacleDTO() {}

    public SpectacleDTO(Spectacle spectacle) {
        this.prix = spectacle.getPrix();
        this.rating = spectacle.getRating();
        this.reviewCount = spectacle.getReviewCount();
        this.description = spectacle.getDescription();
        this.websiteUrl = spectacle.getWebsiteUrl();
        this.placesDisponibles = spectacle.getPlacesDisponibles();
        this.id = spectacle.getId();
        this.titre = spectacle.getTitre();
        this.date = spectacle.getDate();
        this.heureDebut = spectacle.getHeureDebut();
        this.dureeMinutes = spectacle.getDuree();
        this.nombreSpectateurs = spectacle.getNombreSpectateurs();
        this.lieu = spectacle.getLieu() != null
                ? new LieuDTO(spectacle.getLieu())
                : null;

        this.imageUrl = spectacle.getImagePath() != null
                ? buildImageUrl(spectacle.getImagePath())
                : null;
    }

    private String buildImageUrl(String imagePath) {
        return ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/uploads/")
                .path(imagePath)
                .toUriString();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Double getHeureDebut() { return heureDebut; }
    public void setHeureDebut(Double heureDebut) { this.heureDebut = heureDebut; }

    public Double getDureeMinutes() { return dureeMinutes; }
    public void setDureeMinutes(Double dureeMinutes) { this.dureeMinutes = dureeMinutes; }

    public Integer getNombreSpectateurs() { return nombreSpectateurs; }
    public void setNombreSpectateurs(Integer nombreSpectateurs) { this.nombreSpectateurs = nombreSpectateurs; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Float getPrix() { return prix; }
    public void setPrix(Float prix) { this.prix = prix; }

    public Float getRating() { return rating; }
    public void setRating(Float rating) { this.rating = rating; }

    public Integer getReviewCount() { return reviewCount; }
    public void setReviewCount(Integer reviewCount) { this.reviewCount = reviewCount; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getWebsiteUrl() { return websiteUrl; }
    public void setWebsiteUrl(String websiteUrl) { this.websiteUrl = websiteUrl; }

    public Integer getPlacesDisponibles() { return placesDisponibles; }
    public void setPlacesDisponibles(Integer placesDisponibles) { this.placesDisponibles = placesDisponibles; }

    public LieuDTO getLieu() { return lieu; }
    public void setLieu(LieuDTO lieu) { this.lieu = lieu; }

    public List<ArtisteDTO> getArtistes() {
        return artistes;
    }

    public void setArtistes(List<ArtisteDTO> artistes) {
        this.artistes = artistes;
    }

    @Override
    public String toString() {
        return "SpectacleDTO{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", date=" + date +
                ", artistes=" + artistes +
                '}';
    }

    public Spectacle toEntity() {
        Spectacle spectacle = new Spectacle();
        spectacle.setTitre(this.titre);
        spectacle.setDate(this.date);
        spectacle.setHeureDebut(this.heureDebut);
        spectacle.setDuree(this.dureeMinutes);
        spectacle.setNombreSpectateurs(this.nombreSpectateurs);
        spectacle.setPrix(this.prix);
        spectacle.setRating(this.rating);
        spectacle.setReviewCount(this.reviewCount);
        spectacle.setDescription(this.description);
        spectacle.setWebsiteUrl(this.websiteUrl);
        spectacle.setPlacesDisponibles(this.placesDisponibles);
        spectacle.setLieu(this.lieu != null ? this.lieu.toEntity() : null);
        spectacle.setArtiste(this.artistes != null
                 ? this.artistes.stream().map(ArtisteDTO::toEntity).collect(Collectors.toSet())
                 : null);
        return spectacle;
    }
}

