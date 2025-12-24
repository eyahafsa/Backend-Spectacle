package com.example.enicathge.demo.SpectacleBackend.DTO;


public class RubriqueDTO {

    private Integer idRub;
    private Integer idSpectacle;
    private Integer idArtiste;
    private Double heureDebutRubrique;
    private Double dureeRubrique;
    private String type;

    // Constructeur vide
    public RubriqueDTO() {}

    // Constructeur avec tous les champs
    public RubriqueDTO(Integer idRub, Integer idSpectacle, Integer idArtiste,
                       Double heureDebutRubrique, Double dureeRubrique, String type) {
        this.idRub = idRub;
        this.idSpectacle = idSpectacle;
        this.idArtiste = idArtiste;
        this.heureDebutRubrique = heureDebutRubrique;
        this.dureeRubrique = dureeRubrique;
        this.type = type;
    }

    // Getters et Setters
    public Integer getIdRub() {
        return idRub;
    }

    public void setIdRub(Integer idRub) {
        this.idRub = idRub;
    }

    public Integer getIdSpectacle() {
        return idSpectacle;
    }

    public void setIdSpectacle(Integer idSpectacle) {
        this.idSpectacle = idSpectacle;
    }

    public Integer getIdArtiste() {
        return idArtiste;
    }

    public void setIdArtiste(Integer idArtiste) {
        this.idArtiste = idArtiste;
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
}
