package com.example.enicathge.demo.SpectacleBackend.DTO;



import com.example.enicathge.demo.SpectacleBackend.Models.Lieu;
import com.fasterxml.jackson.annotation.JsonProperty;

public class LieuDTO {
    @JsonProperty("id_lieu")  // Renommage de l'attribut ID
    private Long id_lieu;

    @JsonProperty("nom_lieu")
    private String nomLieu;

    @JsonProperty("adresse")
    private String adresse;

    @JsonProperty("capacite")
    private int capacite;

    public LieuDTO(Lieu lieu) {
        this.id_lieu = lieu.getId();
        this.nomLieu = lieu.getNomLieu();
        this.adresse = lieu.getAdresse();
        this.capacite = lieu.getCapacite();
    }

    public LieuDTO() {}

    public Long getIdLieu() {
        return this.id_lieu;
    }

    public String getNomLieu() {
        return this.nomLieu;
    }

    public String getAdresse() {
        return this.adresse;
    }

    public int getCapacite() {
        return this.capacite;
    }

    public Lieu toEntity() {
        Lieu lieu = new Lieu();
        lieu.setNomLieu(this.nomLieu);
        lieu.setAdresse(this.adresse);
        lieu.setCapacite(this.capacite);
        return lieu;
    }
}
