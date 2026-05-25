package com.club.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.club.model.User;
import com.club.util.DbUtil;

public class UserDao {

    public Optional<User> findByIdentifier(String identifier) throws SQLException {
        String sql = "SELECT id, identifiant, mot_de_passe, role FROM utilisateurs WHERE identifiant = ?";
        try (Connection conn = DbUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, identifier);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                User u = new User();
                u.setId(rs.getLong("id"));
                u.setEmail(rs.getString("identifiant"));
                u.setPasswordHash(rs.getString("mot_de_passe"));
                u.setUserType(rs.getString("role"));
                return Optional.of(u);
            }
        }
    }

    public long insert(String identifier, String passwordHash, String role) throws SQLException {
        String sql = "INSERT INTO utilisateurs (identifiant, mot_de_passe, role) VALUES (?, ?, ?)";
        try (Connection conn = DbUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, identifier);
            ps.setString(2, passwordHash);
            ps.setString(3, role);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        }
        throw new SQLException("Impossible de récupérer l'id généré");
    }

    // Obtenir le nombre total d'utilisateurs (utilisé pour calculer le nombre total de pages)
    public int countTotalUsers() throws SQLException {
        String sql = "SELECT COUNT(*) FROM utilisateurs";
        try (Connection conn = DbUtil.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    // Récupérer la liste des utilisateurs par pagination
    public List<User> findUsersByPage(int page, int pageSize) throws SQLException {
        List<User> users = new ArrayList<>();
        int offset = (page - 1) * pageSize;
        // Utiliser **LIMIT** et **OFFSET** pour implémenter la pagination.
        String sql = "SELECT id, identifiant, role FROM utilisateurs LIMIT ? OFFSET ?";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pageSize);
            ps.setInt(2, offset);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    User u = new User();
                    u.setId(rs.getLong("id"));
                    u.setEmail(rs.getString("identifiant"));
                    u.setUserType(rs.getString("role"));
                    users.add(u);
                }
            }
        }
        return users;
    }

    // Supprimer l'utilisateur (correspond à btnModifierUser)
    public void delete(long id) throws SQLException {
        String sql = "DELETE FROM utilisateurs WHERE id = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }
    /**
     * Filtrer les utilisateurs par rôle
     * @param role Chaîne de caractères du rôle (ADMIN, ELU, etc.)
     * @return Liste des utilisateurs correspondants
     */
    public List<User> findUsersByRole(String role) throws SQLException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT id, identifiant, role FROM utilisateurs WHERE role = ?";
        
        try (Connection conn = DbUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, role);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    User u = new User();
                    u.setId(rs.getLong("id"));
                    u.setEmail(rs.getString("identifiant"));
                    u.setUserType(rs.getString("role"));
                    users.add(u);
                }
            }
        }
        return users;
    }
    //更新用户
    public void update(long id, String identifier, String role) throws SQLException {
        //不更新密码，密码修改将有独立的逻辑
        String sql = "UPDATE utilisateurs SET identifiant = ?, role = ? WHERE id = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, identifier);
            ps.setString(2, role);
            ps.setLong(3, id);
            ps.executeUpdate();
        }
    }

    /**
     * 修改用户的密码（哈希值）
     */
    public void updatePassword(long id, String newPasswordHash) throws SQLException {
        String sql = "UPDATE utilisateurs SET mot_de_passe = ? WHERE id = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newPasswordHash);
            ps.setLong(2, id);
            ps.executeUpdate();
        }
    }
}
