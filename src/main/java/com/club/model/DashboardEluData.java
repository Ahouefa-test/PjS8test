package com.club.model;

import java.util.List;

public class DashboardEluData {

    private int totalLicencies;
    private int totalHommes;
    private int totalFemmes;
    private int nombreCommunes;
    private int nombreFederations;
    private String trancheAgeDominante;

    private List<TopItem> topCommunes;
    private List<TopItem> topRegions;
    private List<TopItem> topFederations;
    private List<TopItem> repartitionAges;
    private List<String> regionsDisponibles;
    private List<String> communesDisponibles;
    private List<String> federationsDisponibles;

    public int getTotalLicencies() {
        return totalLicencies;
    }

    public void setTotalLicencies(int totalLicencies) {
        this.totalLicencies = totalLicencies;
    }

    public int getTotalHommes() {
        return totalHommes;
    }

    public void setTotalHommes(int totalHommes) {
        this.totalHommes = totalHommes;
    }

    public int getTotalFemmes() {
        return totalFemmes;
    }

    public void setTotalFemmes(int totalFemmes) {
        this.totalFemmes = totalFemmes;
    }

    public int getNombreCommunes() {
        return nombreCommunes;
    }

    public void setNombreCommunes(int nombreCommunes) {
        this.nombreCommunes = nombreCommunes;
    }

    public int getNombreFederations() {
        return nombreFederations;
    }

    public void setNombreFederations(int nombreFederations) {
        this.nombreFederations = nombreFederations;
    }

    public String getTrancheAgeDominante() {
        return trancheAgeDominante;
    }

    public void setTrancheAgeDominante(String trancheAgeDominante) {
        this.trancheAgeDominante = trancheAgeDominante;
    }

    public List<TopItem> getTopCommunes() {
        return topCommunes;
    }

    public void setTopCommunes(List<TopItem> topCommunes) {
        this.topCommunes = topCommunes;
    }

    public List<TopItem> getTopRegions() {
        return topRegions;
    }

    public void setTopRegions(List<TopItem> topRegions) {
        this.topRegions = topRegions;
    }

    public List<TopItem> getTopFederations() {
        return topFederations;
    }

    public void setTopFederations(List<TopItem> topFederations) {
        this.topFederations = topFederations;
    }

    public List<TopItem> getRepartitionAges() {
        return repartitionAges;
    }

    public void setRepartitionAges(List<TopItem> repartitionAges) {
        this.repartitionAges = repartitionAges;
    }

    public List<String> getRegionsDisponibles() {
        return regionsDisponibles;
    }

    public void setRegionsDisponibles(List<String> regionsDisponibles) {
        this.regionsDisponibles = regionsDisponibles;
    }

    public List<String> getCommunesDisponibles() {
        return communesDisponibles;
    }

    public void setCommunesDisponibles(List<String> communesDisponibles) {
        this.communesDisponibles = communesDisponibles;
    }

    public List<String> getFederationsDisponibles() {
        return federationsDisponibles;
    }

    public void setFederationsDisponibles(List<String> federationsDisponibles) {
        this.federationsDisponibles = federationsDisponibles;
    }

    public static class TopItem {
        private String label;
        private int value;

        public TopItem(String label, int value) {
            this.label = label;
            this.value = value;
        }

        public String getLabel() {
            return label;
        }

        public int getValue() {
            return value;
        }
    }
}