package com.example.enicathge.demo.SpectacleBackend.DTO;

import com.example.enicathge.demo.SpectacleBackend.Models.Reservation;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class ReservationDTO {
    @JsonProperty("id")  // This matches the incoming JSON

    private Long id;
    @JsonProperty("nbPlaces")  // This matches the incoming JSON

    private int nbPlaces;
    @JsonProperty("clientId")  // This matches the incoming JSON
    private ClientDTO client;

    @JsonProperty("spectacleId")  // Add this for consistency
    private SpectacleDTO spectacle;
    @JsonProperty("dateReservation")  // This matches the incoming JSON

    private LocalDate dateReservation;

    // 🆕 Champs ajoutés

    @NotBlank(message = "La catégorie est obligatoire")
    @JsonProperty("categorie")
    private String categorie;

    @NotNull
    @JsonProperty("prixUnitaire")
    private Double prixUnitaire;

    @NotNull
    @JsonProperty("prixTotal")
    private Double prixTotal;

    @NotBlank
    @JsonProperty("statutPaiement")
    private String statutPaiement;

    // Modifiez les getters/setters pour les Double
    public Double getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(Double prixUnitaire) {
        if (prixUnitaire == null || prixUnitaire <= 0) {
            throw new IllegalArgumentException("Prix unitaire invalide");
        }
        this.prixUnitaire = prixUnitaire;
    }

    public ReservationDTO() {
    }

    public ReservationDTO(Reservation reservation) {
        this.id = reservation.getId();
        this.nbPlaces = reservation.getNbPlaces();
        this.client = reservation.getClient() != null ? new ClientDTO(reservation.getClient()) : null;
        this.spectacle = reservation.getSpectacle() != null ? new SpectacleDTO(reservation.getSpectacle()) : null;
        this.dateReservation = reservation.getDateReservation();
        this.categorie = reservation.getCategorie();
        this.prixUnitaire = reservation.getPrixUnitaire();
        this.prixTotal = reservation.getPrixTotal();
        this.statutPaiement = reservation.getStatutPaiement();
    }

    public ReservationDTO(Long id, int nbPlaces, ClientDTO client, SpectacleDTO spectacle, LocalDate dateReservation,
                          String categorie, double prixUnitaire, double prixTotal, String statutPaiement) {
        this.id = id;
        this.nbPlaces = nbPlaces;
        this.client = client;
        this.spectacle = spectacle;
        this.dateReservation = dateReservation;
        this.categorie = categorie;
        this.prixUnitaire = prixUnitaire;
        this.prixTotal = prixTotal;
        this.statutPaiement = statutPaiement;
    }

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getNbPlaces() { return nbPlaces; }
    public void setNbPlaces(int nbPlaces) { this.nbPlaces = nbPlaces; }

    public ClientDTO getClientId() { return client; }
    public void setClientId(ClientDTO clientId) { this.client = clientId; }

    public SpectacleDTO getSpectacleId() { return spectacle; }
    public void setSpectacleId(SpectacleDTO spectacleId) { this.spectacle = spectacleId; }

    public LocalDate getDateReservation() { return dateReservation; }
    public void setDateReservation(LocalDate dateReservation) { this.dateReservation = dateReservation; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public void setPrixUnitaire(double prixUnitaire) { this.prixUnitaire = prixUnitaire; }

    public double getPrixTotal() { return prixTotal; }
    public void setPrixTotal(double prixTotal) { this.prixTotal = prixTotal; }

    public String getStatutPaiement() { return statutPaiement; }
    public void setStatutPaiement(String statutPaiement) { this.statutPaiement = statutPaiement; }
}

