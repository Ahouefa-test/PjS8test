package com.club.model;

public class ClubOrganisation {

    private int id;
    private String slug;
    private String nomOfficiel;
    private String description;
    private String emailContact;
    private String telephone;
    private String codeCommune;
    private String codeFederation;
    private String logoUrl;
    private int presidentUtilisateurId;

    public ClubOrganisation() {}

    public ClubOrganisation(String slug, String nomOfficiel, String emailContact,
                             String telephone, String codeCommune, String codeFederation,
                             String logoUrl, int presidentUtilisateurId) {
        this.slug                   = slug;
        this.nomOfficiel            = nomOfficiel;
        this.emailContact           = emailContact;
        this.telephone              = telephone;
        this.codeCommune            = codeCommune;
        this.codeFederation         = codeFederation;
        this.logoUrl                = logoUrl;
        this.presidentUtilisateurId = presidentUtilisateurId;
    }

    // --- Getters ---
    public int getId()                      { return id; }
    public String getSlug()                 { return slug; }
    public String getNomOfficiel()          { return nomOfficiel; }
    public String getDescription()          { return description; }
    public String getEmailContact()         { return emailContact; }
    public String getTelephone()            { return telephone; }
    public String getCodeCommune()          { return codeCommune; }
    public String getCodeFederation()       { return codeFederation; }
    public String getLogoUrl()              { return logoUrl; }
    public int getPresidentUtilisateurId()  { return presidentUtilisateurId; }

    // --- Setters ---
    public void setId(int id)                                          { this.id = id; }
    public void setSlug(String slug)                                   { this.slug = slug; }
    public void setNomOfficiel(String nomOfficiel)                     { this.nomOfficiel = nomOfficiel; }
    public void setDescription(String description)                     { this.description = description; }
    public void setEmailContact(String emailContact)                   { this.emailContact = emailContact; }
    public void setTelephone(String telephone)                         { this.telephone = telephone; }
    public void setCodeCommune(String codeCommune)                     { this.codeCommune = codeCommune; }
    public void setCodeFederation(String codeFederation)               { this.codeFederation = codeFederation; }
    public void setLogoUrl(String logoUrl)                             { this.logoUrl = logoUrl; }
    public void setPresidentUtilisateurId(int presidentUtilisateurId)  { this.presidentUtilisateurId = presidentUtilisateurId; }
}
