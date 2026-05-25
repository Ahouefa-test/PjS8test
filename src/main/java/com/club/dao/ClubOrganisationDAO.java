package com.club.dao;

import com.club.model.ClubOrganisation;

import java.sql.*;

public class ClubOrganisationDAO {

    private Connection connection;

    public ClubOrganisationDAO(Connection connection) {
        this.connection = connection;
    }

    /**
     * Crée une nouvelle organisation de club.
     * Retourne l'id généré, ou -1 en cas d'erreur.
     */
    public int save(ClubOrganisation org) {

        String sql = """
                INSERT INTO club_organisations
                    (slug, nom_officiel, description, email_contact, telephone,
                     code_commune, code_federation, logo_url, president_utilisateur_id)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, org.getSlug());
            ps.setString(2, org.getNomOfficiel());
            ps.setString(3, org.getDescription());
            ps.setString(4, org.getEmailContact());
            ps.setString(5, org.getTelephone());
            ps.setString(6, org.getCodeCommune());
            ps.setString(7, org.getCodeFederation());
            ps.setString(8, org.getLogoUrl());
            ps.setInt   (9, org.getPresidentUtilisateurId());

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    /**
     * Récupère une organisation par l'id du président.
     * Retourne null si non trouvée.
     */
    public ClubOrganisation findByPresidentId(int presidentId) {

        String sql = "SELECT * FROM club_organisations WHERE president_utilisateur_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, presidentId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapResultSet(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Récupère une organisation par son id.
     */
    public ClubOrganisation findById(int id) {

        String sql = "SELECT * FROM club_organisations WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapResultSet(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    private ClubOrganisation mapResultSet(ResultSet rs) throws SQLException {
        ClubOrganisation org = new ClubOrganisation();
        org.setId                    (rs.getInt   ("id"));
        org.setSlug                  (rs.getString("slug"));
        org.setNomOfficiel           (rs.getString("nom_officiel"));
        org.setDescription           (rs.getString("description"));
        org.setEmailContact          (rs.getString("email_contact"));
        org.setTelephone             (rs.getString("telephone"));
        org.setCodeCommune           (rs.getString("code_commune"));
        org.setCodeFederation        (rs.getString("code_federation"));
        org.setLogoUrl               (rs.getString("logo_url"));
        org.setPresidentUtilisateurId(rs.getInt   ("president_utilisateur_id"));
        return org;
    }
}
