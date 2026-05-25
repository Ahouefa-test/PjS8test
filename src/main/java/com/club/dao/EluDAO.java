package com.club.dao;

import com.club.model.Elu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EluDAO {

    private Connection connection;

    public EluDAO(Connection connection) {
        this.connection = connection;
    }
    // recupere les elus dans la table utilisateur ( role y est )
public Elu getEluByUtilisateurId(int utilisateurId) {
    String sql = """
        SELECT e.utilisateur_id, e.institution, u.identifiant, u.role
        FROM elus e
        JOIN utilisateurs u ON e.utilisateur_id = u.id
        WHERE e.utilisateur_id = ?
    """;

    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setInt(1, utilisateurId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Elu(
                    rs.getInt("utilisateur_id"),
                    rs.getString("identifiant"),
                    rs.getString("role"),
                    rs.getString("institution")
            );
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}
    public boolean isElu(int utilisateurId) {
        String sql = "SELECT COUNT(*) FROM elus WHERE utilisateur_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, utilisateurId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}