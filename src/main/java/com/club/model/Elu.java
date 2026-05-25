package com.club.model;

public class Elu {
    private int utilisateurId;
    private String identifiant;
    private String role;
    private String institution;

    // Constructeur
    public Elu() {}

    public Elu(int utilisateurId, String identifiant, String role, String institution) {
    this.utilisateurId = utilisateurId;
    this.identifiant = identifiant;
    this.role = role;
    this.institution = institution;}

    // Getters - Setters
    public int getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(int utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }
}
