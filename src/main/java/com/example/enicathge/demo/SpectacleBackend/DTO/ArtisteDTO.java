package com.example.enicathge.demo.SpectacleBackend.DTO;

import com.example.enicathge.demo.SpectacleBackend.Models.Artiste;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ArtisteDTO {
    @JsonProperty("idArt")
    private Integer idArt;

    @JsonProperty("nomArt")
    private String nomArt;

    @JsonProperty("prenomArt")
    private String prenomArt;

    @JsonProperty("specialite")
    private String specialite;



    // Constructeurs
    public ArtisteDTO() {}

    // Getters et setters
    public Integer getIdArt() {
        return idArt;
    }

    public void setIdArt(Integer idArt) {
        this.idArt = idArt;
    }

    public ArtisteDTO(Artiste artiste) {
        this.idArt = artiste.getIdArt();
        this.nomArt = artiste.getNomArt();
        this.prenomArt = artiste.getPrenomArt();
        this.specialite = artiste.getSpecialite();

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



    @Override
    public String toString() {
        return "ArtisteDTO{" +
                "idArt=" + idArt +
                ", nomArt='" + nomArt + '\'' +
                ", prenomArt='" + prenomArt + '\'' +
                ", specialite='" + specialite + '\'' +

                '}';
    }
    public Artiste toEntity() {
        Artiste artiste = new Artiste();
        artiste.setIdArt(this.idArt);
        artiste.setNomArt(this.nomArt);
        artiste.setPrenomArt(this.prenomArt);
        artiste.setSpecialite(this.specialite);

        return artiste;
    }
}