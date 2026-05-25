package com.club.model;

import java.io.Serializable;

/**
 * Modèle représentant un club sportif.
 * Correspond aux données des tables club_stats et geographies de la base de
 * données.
 * Même structure que User.java : attributs privés + getters/setters.
 */
public class Club implements Serializable {

    private static final long serialVersionUID = 1L;

    /*
     * =====================================================
     * ATTRIBUTS — correspondent aux colonnes de la BDD
     * club_stats : code_commune, code_federation, total_actifs, total_general
     * geographies : commune, region
     * federations : libelle_federation
     * ======================================================
     */

    private int id;

    /* Identifiant de la commune (ex: "75056" pour Paris) */
    private String codeCommune;

    /* Nom de la commune (ex: "Paris") */
    private String commune;

    /* Région (ex: "Île-de-France") */
    private String region;

    /* Code de la fédération (ex: "111" pour Football) */
    private String codeFederation;

    /* Nom complet de la fédération (ex: "Fédération Française de Football") */
    private String libelleFederation;

    /* Nombre de clubs actifs dans cette commune pour cette fédération */
    private int totalActifs;

    /* Nombre total de clubs (actifs + inactifs) */
    private int totalGeneral;

    /* Coordonnées GPS pour placer le marqueur sur la carte */
    private double latitude;
    private double longitude;
    /* Nbr total de licenciés: hommes et femmes */
    private int totalFemmes;
    private int totalHommes;

    /*
     * =====================================================
     * CONSTRUCTEURS
     * ======================================================
     */

    public Club() {
    }

    /* Constructeur complet — pour créer un club avec toutes ses données */
    public Club(int id, String codeCommune, String commune, String region,
            String codeFederation, String libelleFederation,
            int totalActifs, int totalGeneral,
            double latitude, double longitude,
            int totalFemmes, int totalHommes) {
        this.id = id;
        this.codeCommune = codeCommune;
        this.commune = commune;
        this.region = region;
        this.codeFederation = codeFederation;
        this.libelleFederation = libelleFederation;
        this.totalActifs = totalActifs;
        this.totalGeneral = totalGeneral;
        this.latitude = latitude;
        this.longitude = longitude;
        this.totalFemmes = totalFemmes;
        this.totalHommes = totalHommes;
    }
    /*
     * =====================================================
     * GETTERS ET SETTERS
     * Permettent d'accéder et modifier les attributs privés
     * depuis d'autres classes (DAO, Servlet, JSP)
     * ======================================================
     */

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodeCommune() {
        return codeCommune;
    }

    public void setCodeCommune(String codeCommune) {
        this.codeCommune = codeCommune;
    }

    public String getCommune() {
        return commune;
    }

    public void setCommune(String commune) {
        this.commune = commune;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCodeFederation() {
        return codeFederation;
    }

    public void setCodeFederation(String codeFederation) {
        this.codeFederation = codeFederation;
    }

    public String getLibelleFederation() {
        return libelleFederation;
    }

    public void setLibelleFederation(String libelleFederation) {
        this.libelleFederation = libelleFederation;
    }

    public int getTotalActifs() {
        return totalActifs;
    }

    public void setTotalActifs(int totalActifs) {
        this.totalActifs = totalActifs;
    }

    public int getTotalGeneral() {
        return totalGeneral;
    }

    public void setTotalGeneral(int totalGeneral) {
        this.totalGeneral = totalGeneral;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public int getTotalFemmes() {
        return totalFemmes;
    }

    public void setTotalFemmes(int totalFemmes) {
        this.totalFemmes = totalFemmes;
    }

    public int getTotalHommes() {
        return totalHommes;
    }

    public void setTotalHommes(int totalHommes) {
        this.totalHommes = totalHommes;
    }

    /*
     * =====================================================
     * toString() — Utile pour déboguer dans les logs
     * Ex: System.out.println(club) affichera les infos du club
     * ======================================================
     */
    @Override
    public String toString() {
        return "Club{" +
                "id=" + id +
                ", commune='" + commune + '\'' +
                ", federation='" + libelleFederation + '\'' +
                ", totalClubs=" + totalActifs +
                ", statsH=" + totalHommes + // Ajouté pour le debug
                ", statsF=" + totalFemmes + // Ajouté pour le debug
                ", region='" + region + '\'' +
                '}';
    }
}