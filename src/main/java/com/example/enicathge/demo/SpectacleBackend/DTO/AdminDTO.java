package com.example.enicathge.demo.SpectacleBackend.DTO;

import com.example.enicathge.demo.SpectacleBackend.Models.Client;

public class AdminDTO {
    private Long id_admin;
    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;


    // Constructeurs
    public AdminDTO() {
    }
    public AdminDTO(Client client) {
        this.id_admin = client.getId_client();
        this.nom = client.getNom();
        this.prenom = client.getPrenom();
        this.email = client.getEmail();
        this.motDePasse = client.getMotDePasse();

    }

    public AdminDTO(Long id_client,String nom, String prenom, String email, String motDePasse, String dateNaissance, Client.Sexe sexe, String telephone) {

        this.id_admin = id_client;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.motDePasse = motDePasse;
    }

    // Getters et Setters
    public String getNom() {
        return nom;
    }
    public Long getId_client() {
        return id_admin;
    }
    public void setId_client(Long email) {
        this.id_admin = email;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    @Override
    public String toString() {
        return "ClientDTO{" +
                "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", motDePasse='" + motDePasse + '\'' +
                '}';
    }
}
