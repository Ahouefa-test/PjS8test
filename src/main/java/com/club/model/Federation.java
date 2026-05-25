package com.club.model;

import java.util.ArrayList;
import java.util.List;

public class Federation {

    private int id;
    private String code_federation;
    private String libelle_federation;
    private List<Club> clubs;

    public Federation() {
        this.clubs = new ArrayList<>();
    }

    public Federation(int id, String code_federation, String libelle_federation) {

        this.id = id;
        this.code_federation = code_federation;
        this.libelle_federation = libelle_federation;
        this.clubs = new ArrayList<>();
    }
    // ajout du club
    public void ajouterClub(Club club) {
        this.clubs.add(club);
    }

    // delete club
    public void supprimerClub(Club club) {
        this.clubs.remove(club);
    }

    // Getters / Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode_federation() {
        return code_federation;
    }

    public void setCode_federation(String code_federation) {
        this.code_federation = code_federation;
    }

    public String getLibelle_federation() {
        return libelle_federation;
    }

    public void setLibelle_federation(String libelle_federation) {
        this.libelle_federation = libelle_federation;
    }

    public List<Club> getClubs() {      
        return clubs;
    }

    public void setClubs(List<Club> clubs) {
        this.clubs = clubs;
    }
}