package com.club.model;

public class ClassementStat {

    private String codeCommune;
    private String commune;
    private int totalLicencies;

    public ClassementStat(String codeCommune, String commune, int totalLicencies) {
        this.codeCommune = codeCommune;
        this.commune = commune;
        this.totalLicencies = totalLicencies;
    }

    public String getCodeCommune() {
        return codeCommune;
    }

    public String getCommune() {
        return commune;
    }

    public int getTotalLicencies() {
        return totalLicencies;
    }
}