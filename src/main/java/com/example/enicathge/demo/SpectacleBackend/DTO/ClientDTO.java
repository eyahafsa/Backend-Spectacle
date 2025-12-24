package com.example.enicathge.demo.SpectacleBackend.DTO;

import com.example.enicathge.demo.SpectacleBackend.Models.Client;

public class ClientDTO {

    private Long id_client;
    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;
    private String dateNaissance;
    private Client.Sexe sexe;
    private String telephone;

    public ClientDTO() {
    }
    public ClientDTO(Client client) {
        this.id_client = client.getId_client();
        this.nom = client.getNom();
        this.prenom = client.getPrenom();
        this.email = client.getEmail();
        this.motDePasse = client.getMotDePasse();
        this.dateNaissance = client.getDateNaissance().toString();
        this.sexe = client.getSexe();
        this.telephone = client.getTelephone();
    }

    public ClientDTO(Long id_client,String nom, String prenom, String email, String motDePasse, String dateNaissance, Client.Sexe sexe, String telephone) {

        this.id_client = id_client;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.dateNaissance = dateNaissance;
        this.sexe = sexe;
        this.telephone = telephone;
    }

    // Getters et Setters
    public String getNom() {
        return nom;
    }
    public Long getId_client() {
        return id_client;
    }
    public void setId_client(Long email) {
        this.id_client = email;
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

    public String getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(String dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public Client.Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Client.Sexe sexe) {
        this.sexe = sexe;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    @Override
    public String toString() {
        return "ClientDTO{" +
                "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", motDePasse='" + motDePasse + '\'' +
                ", dateNaissance='" + dateNaissance + '\'' +
                ", sexe='" + sexe + '\'' +
                ", telephone='" + telephone + '\'' +
                '}';
    }
}