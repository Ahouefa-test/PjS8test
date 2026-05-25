package com.club.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;

import com.club.util.DbUtil;

public class LogDao {
    // Récupérer les logs par pagination
    public Vector<Vector<Object>> getLogsParPage(int page, int pageSize) throws SQLException {
        Vector<Vector<Object>> data = new Vector<>();
        int offset = (page - 1) * pageSize;

        String sql = "SELECT horodatage, adresse_ip, identifiant_utilise, type_action, statut " +
                "FROM journaux_acces ORDER BY horodatage DESC LIMIT ? OFFSET ?";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pageSize);
            ps.setInt(2, offset);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Vector<Object> row = new Vector<>();
                    row.add(rs.getTimestamp("horodatage"));
                    row.add(rs.getString("adresse_ip"));
                    row.add(rs.getString("identifiant_utilise"));
                    row.add(rs.getString("type_action"));
                    row.add(rs.getString("statut"));
                    data.add(row);
                }
            }
        }
        return data;
    }

    // Obtenir le nombre total de logs, utilisé pour calculer le nombre total de pages.
    public int getTotalCount() throws SQLException {
        String sql = "SELECT COUNT(*) FROM journaux_acces";
        try (Connection conn = DbUtil.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }
    //Recherche par date
    public Vector<Vector<Object>> searchByDate(String dateStr) throws SQLException {
        Vector<Vector<Object>> data = new Vector<>();
        // 使用 DATE(horodatage) 匹配用户输入的 yyyy-MM-dd
        String sql = "SELECT horodatage, adresse_ip, identifiant_utilise, type_action, statut " +
                "FROM journaux_acces WHERE DATE(horodatage) = ? ORDER BY horodatage DESC";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dateStr);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Vector<Object> row = new Vector<>();
                    row.add(rs.getTimestamp("horodatage"));
                    row.add(rs.getString("adresse_ip"));
                    row.add(rs.getString("identifiant_utilise"));
                    row.add(rs.getString("type_action"));
                    row.add(rs.getString("statut"));
                    data.add(row);
                }
            }
        }
        return data;
    }

    // Correspond à btnRechercherIP : filtrer par IP
    public Vector<Vector<Object>> searchByIp(String ip) throws SQLException {
        Vector<Vector<Object>> data = new Vector<>();
        String sql = "SELECT horodatage, adresse_ip, identifiant_utilise, type_action, statut " +
                "FROM journaux_acces WHERE adresse_ip LIKE ? ORDER BY horodatage DESC";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + ip + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Vector<Object> row = new Vector<>();
                    row.add(rs.getTimestamp("horodatage"));
                    row.add(rs.getString("adresse_ip"));
                    row.add(rs.getString("identifiant_utilise"));
                    row.add(rs.getString("type_action"));
                    row.add(rs.getString("statut"));
                    data.add(row);
                }
            }
        }
        return data;
    }

    /**
     * 根据用户的登录标识（identifiant_utilise）进行模糊检索系统连接日志
     */
    public Vector<Vector<Object>> searchByIdentifiant(String identifiant) throws SQLException {
        Vector<Vector<Object>> data = new Vector<>();
        String sql = """
                 SELECT horodatage, adresse_ip, identifiant_utilise, type_action, statut 
                 FROM journaux_acces 
                 WHERE identifiant_utilise LIKE ? 
                 ORDER BY horodatage DESC 
                 LIMIT 100
                 """;
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + identifiant.trim() + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Vector<Object> row = new Vector<>();
                    row.add(rs.getTimestamp("horodatage"));
                    row.add(rs.getString("adresse_ip"));
                    row.add(rs.getString("identifiant_utilise"));
                    row.add(rs.getString("type_action"));
                    row.add(rs.getString("statut"));
                    data.add(row);
                }
            }
        }
        return data;
    }
}
