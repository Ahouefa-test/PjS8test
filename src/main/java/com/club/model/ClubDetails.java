package com.club.model;

public class ClubDetails {

    private int id;
    private int idClub;
    private String description;
    private String horaires;
    private String telephone;
    private String siteWeb;
    private String equipements;

    public ClubDetails() {}

    public ClubDetails(int idClub, String description, String horaires,
                       String telephone, String siteWeb, String equipements) {
        this.idClub      = idClub;
        this.description = description;
        this.horaires    = horaires;
        this.telephone   = telephone;
        this.siteWeb     = siteWeb;
        this.equipements = equipements;
    }

    // --- Getters ---
    public int getId()             { return id; }
    public int getIdClub()         { return idClub; }
    public String getDescription() { return description; }
    public String getHoraires()    { return horaires; }
    public String getTelephone()   { return telephone; }
    public String getSiteWeb()     { return siteWeb; }
    public String getEquipements() { return equipements; }

    // --- Setters ---
    public void setId(int id)                     { this.id = id; }
    public void setIdClub(int idClub)             { this.idClub = idClub; }
    public void setDescription(String description){ this.description = description; }
    public void setHoraires(String horaires)      { this.horaires = horaires; }
    public void setTelephone(String telephone)    { this.telephone = telephone; }
    public void setSiteWeb(String siteWeb)        { this.siteWeb = siteWeb; }
    public void setEquipements(String equipements){ this.equipements = equipements; }
}
