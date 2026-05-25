package com.club.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ClubPublication {

    private int id;
    private int clubId;
    private String typePublication; // NEWS | EVENEMENT | COTISATION
    private String titre;
    private String corps;
    private LocalDateTime debutEvenement;
    private LocalDateTime finEvenement;
    private BigDecimal montantFrais;
    private String devise;
    private String libelleFrais;
    private String statut;
    private int auteurUtilisateurId;

    public ClubPublication() {}

    // --- Getters ---
    public int getId()                       { return id; }
    public int getClubId()                   { return clubId; }
    public String getTypePublication()       { return typePublication; }
    public String getTitre()                 { return titre; }
    public String getCorps()                 { return corps; }
    public LocalDateTime getDebutEvenement() { return debutEvenement; }
    public LocalDateTime getFinEvenement()   { return finEvenement; }
    public BigDecimal getMontantFrais()      { return montantFrais; }
    public String getDevise()                { return devise; }
    public String getLibelleFrais()          { return libelleFrais; }
    public String getStatut()                { return statut; }
    public int getAuteurUtilisateurId()      { return auteurUtilisateurId; }

    // --- Setters ---
    public void setId(int id)                                   { this.id = id; }
    public void setClubId(int clubId)                           { this.clubId = clubId; }
    public void setTypePublication(String typePublication)      { this.typePublication = typePublication; }
    public void setTitre(String titre)                          { this.titre = titre; }
    public void setCorps(String corps)                          { this.corps = corps; }
    public void setDebutEvenement(LocalDateTime debutEvenement) { this.debutEvenement = debutEvenement; }
    public void setFinEvenement(LocalDateTime finEvenement)     { this.finEvenement = finEvenement; }
    public void setMontantFrais(BigDecimal montantFrais)        { this.montantFrais = montantFrais; }
    public void setDevise(String devise)                        { this.devise = devise; }
    public void setLibelleFrais(String libelleFrais)            { this.libelleFrais = libelleFrais; }
    public void setStatut(String statut)                        { this.statut = statut; }
    public void setAuteurUtilisateurId(int auteurUtilisateurId) { this.auteurUtilisateurId = auteurUtilisateurId; }
}
