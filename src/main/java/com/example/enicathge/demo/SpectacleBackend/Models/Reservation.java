package com.example.enicathge.demo.SpectacleBackend.Models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nb_places", nullable = false)
    private int nbPlaces;

    @ManyToOne
    @JoinColumn(name = "client_id_client")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "spectacle_id_spec")
    private Spectacle spectacle;

    @Column(name = "date_reservation")
    private LocalDate dateReservation;



    @Column(name = "prix_unitaire", nullable = false)
    private double prixUnitaire;

    @Column(name = "prix_total", nullable = false)
    private double prixTotal;

    @Column(name = "statut_paiement")
    private String statutPaiement;

    @Column(nullable = false)
    private String categorie;

    // Modifiez les setters pour la validation
    public void setCategorie(String categorie) {
        if (categorie == null || categorie.trim().isEmpty()) {
            throw new IllegalArgumentException("La catégorie est obligatoire");
        }
        this.categorie = categorie;
    }

    // Constructeurs
    public Reservation() {}

    public Reservation(int nbPlaces, Client client, Spectacle spectacle, LocalDate dateReservation,
                       String categorie, double prixUnitaire, double prixTotal, String statutPaiement) {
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

    public int getNbPlaces() { return nbPlaces; }
    public void setNbPlaces(int nbPlaces) { this.nbPlaces = nbPlaces; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public Spectacle getSpectacle() { return spectacle; }
    public void setSpectacle(Spectacle spectacle) { this.spectacle = spectacle; }

    public LocalDate getDateReservation() { return dateReservation; }
    public void setDateReservation(LocalDate dateReservation) { this.dateReservation = dateReservation; }

    public String getCategorie() { return categorie; }

    public double getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(double prixUnitaire) { this.prixUnitaire = prixUnitaire; }

    public double getPrixTotal() { return prixTotal; }
    public void setPrixTotal(double prixTotal) { this.prixTotal = prixTotal; }

    public String getStatutPaiement() { return statutPaiement; }
    public void setStatutPaiement(String statutPaiement) { this.statutPaiement = statutPaiement; }
}
