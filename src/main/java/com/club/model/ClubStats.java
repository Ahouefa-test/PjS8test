package com.club.model;

public class ClubStats {
    private int id;
    private int totalActifs;
    private int totalGeneral;

    // Constructeur vide
    public ClubStats() {
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
}