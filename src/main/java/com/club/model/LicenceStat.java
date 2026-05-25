package com.club.model;

public class LicenceStat {

    private int id;
    private String codeCommune;
    private String codeFederation;
    private String sexe;
    private String trancheAge;
    private int nombre;

    public LicenceStat() {
    }

    public LicenceStat(int id, String codeCommune, String codeFederation,
            String sexe, String trancheAge, int nombre) {
        this.id = id;
        this.codeCommune = codeCommune;
        this.codeFederation = codeFederation;
        this.sexe = sexe;
        this.trancheAge = trancheAge;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getCodeCommune() {
        return codeCommune;
    }

    public String getCodeFederation() {
        return codeFederation;
    }

    public String getSexe() {
        return sexe;
    }

    public String getTrancheAge() {
        return trancheAge;
    }

    public int getNombre() {
        return nombre;
    }
}