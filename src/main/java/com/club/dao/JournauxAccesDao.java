package com.club.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.club.util.DbUtil;

public class JournauxAccesDao {

    private static final int MAX_IDENTIFIANT = 50;
    private static final int MAX_TYPE_ACTION = 100;

    /**
     * Journalise une action d'accès (connexion, inscription, etc.).
     */
    public void enregistrer(String adresseIp, String identifiantUtilise, String typeAction, String statut, String details)
            throws SQLException {
        if (adresseIp == null || adresseIp.isBlank()) {
            adresseIp = "0.0.0.0";
        }
        String ident = truncate(identifiantUtilise, MAX_IDENTIFIANT);
        if (ident != null && ident.isEmpty()) {
            ident = null;
        }
        String type = truncate(typeAction, MAX_TYPE_ACTION);
        if (type == null || type.isEmpty()) {
            type = "AUTRE";
        }
        String sql = "INSERT INTO journaux_acces (adresse_ip, identifiant_utilise, type_action, statut, details) VALUES (?,?,?,?,?)";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, adresseIp);
            ps.setString(2, ident);
            ps.setString(3, type);
            ps.setString(4, statut);
            ps.setString(5, truncate(details, 65535));
            // 中文：这里真正执行 INSERT，把访问事件写入 journaux_acces。/ Francais : C'est ici que l'INSERT est execute pour persister l'evenement d'acces.
            ps.executeUpdate();
        }
    }

    public void enregistrerConnexion(String adresseIp, String identifiantUtilise, String statut, String details)
            throws SQLException {
        enregistrer(adresseIp, identifiantUtilise, "CONNEXION", statut, details);
    }

    private static String truncate(String s, int max) {
        if (s == null) {
            return null;
        }
        String t = s.trim();
        if (t.length() <= max) {
            return t;
        }
        return t.substring(0, max);
    }
}
