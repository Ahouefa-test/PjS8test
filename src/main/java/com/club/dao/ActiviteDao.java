package com.club.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.club.util.DbUtil;

public class ActiviteDao {

    // Récupérer l'ID du club lié à l'email du responsable connecté
    public int obtenirIdClubParEmail(String email) throws SQLException {
        String sql = "SELECT id_club FROM responsable_club WHERE email_utilisateur = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_club");
                }
            }
        }
        return -1; // Aucun club associé trouvé
    }

    // Lister uniquement les activités du club concerné
    public List<Map<String, Object>> listerParClub(int idClub) throws SQLException {
        List<Map<String, Object>> activites = new ArrayList<>();
        String sql = "SELECT id, nom_activite, description FROM activites WHERE id_club = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idClub);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> act = new HashMap<>();
                    act.put("id", rs.getInt("id"));
                    act.put("nom", rs.getString("nom_activite"));
                    act.put("description", rs.getString("description"));
                    activites.add(act);
                }
            }
        }
        return activites;
    }

    // Créer une activité
    public void ajouter(String nom, String description, int idClub) throws SQLException {
        String sql = "INSERT INTO activites (nom_activite, description, id_club) VALUES (?, ?, ?)";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nom);
            ps.setString(2, description);
            ps.setInt(3, idClub);
            ps.executeUpdate();
        }
    }

    // Modifier une activité
    public void modifier(int id, String nom, String description, int idClub) throws SQLException {
        // Le filtre id_club = ? est une sécurité essentielle pour éviter le piratage d'ID
        String sql = "UPDATE activites SET nom_activite = ?, description = ? WHERE id = ? AND id_club = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nom);
            ps.setString(2, description);
            ps.setInt(3, id);
            ps.setInt(4, idClub);
            ps.executeUpdate();
        }
    }

    // Supprimer une activité
    public void supprimer(int id, int idClub) throws SQLException {
        String sql = "DELETE FROM activites WHERE id = ? AND id_club = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setInt(2, idClub);
            ps.executeUpdate();
        }
    }
}
