package com.club.dao;

import com.club.model.ClubDetails;

import java.sql.*;

public class ClubDetailsDAO {

    private Connection connection;

    public ClubDetailsDAO(Connection connection) {
        this.connection = connection;
    }

    /**
     * Insère ou met à jour les détails d'un club.
     * Retourne true si l'opération a réussi.
     */
    public boolean saveDetails(ClubDetails details) {

        String sql = """
                INSERT INTO club_details
                    (club_id, description, horaires, telephone, site_web, equipements)
                VALUES (?, ?, ?, ?, ?, ?)
                ON DUPLICATE KEY UPDATE
                    description  = VALUES(description),
                    horaires     = VALUES(horaires),
                    telephone    = VALUES(telephone),
                    site_web     = VALUES(site_web),
                    equipements  = VALUES(equipements),
                    maj_le       = CURRENT_TIMESTAMP
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, details.getIdClub());
            ps.setString(2, details.getDescription());
            ps.setString(3, details.getHoraires());
            ps.setString(4, details.getTelephone());
            ps.setString(5, details.getSiteWeb());
            ps.setString(6, details.getEquipements());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Récupère les détails d'un club par son id.
     * Retourne null si aucun détail n'existe encore.
     */
    public ClubDetails findByClubId(int idClub) {

        String sql = "SELECT * FROM club_details WHERE club_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idClub);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    ClubDetails details = new ClubDetails();
                    details.setId(rs.getInt("id"));
                    details.setIdClub(rs.getInt("club_id"));
                    details.setDescription(rs.getString("description"));
                    details.setHoraires(rs.getString("horaires"));
                    details.setTelephone(rs.getString("telephone"));
                    details.setSiteWeb(rs.getString("site_web"));
                    details.setEquipements(rs.getString("equipements"));
                    return details;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}