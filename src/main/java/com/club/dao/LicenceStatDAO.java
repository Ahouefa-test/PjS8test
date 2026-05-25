package com.club.dao;

import com.club.model.LicenceStat;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LicenceStatDAO {

    private Connection connection;

    public LicenceStatDAO(Connection connection) {
        this.connection = connection;
    }

    public List<LicenceStat> rechercherLicencies(String codeCommune, String codeFederation, String sexe) {
        List<LicenceStat> stats = new ArrayList<>();

        String sql = """
                    SELECT id, code_commune, code_federation, sexe, tranche_age, nombre
                    FROM licence_stats
                    WHERE (? IS NULL OR code_commune = ?)
                      AND (? IS NULL OR code_federation = ?)
                      AND (? IS NULL OR sexe = ?)
                    LIMIT 100
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            String commune = emptyToNull(codeCommune);
            String federation = emptyToNull(codeFederation);
            String genre = emptyToNull(sexe);

            ps.setString(1, commune);
            ps.setString(2, commune);

            ps.setString(3, federation);
            ps.setString(4, federation);

            ps.setString(5, genre);
            ps.setString(6, genre);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                stats.add(mapLicenceStat(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return stats;
    }

    private LicenceStat mapLicenceStat(ResultSet rs) throws SQLException {
        return new LicenceStat(
                rs.getInt("id"),
                rs.getString("code_commune"),
                rs.getString("code_federation"),
                rs.getString("sexe"),
                rs.getString("tranche_age"),
                rs.getInt("nombre"));
    }

    private String emptyToNull(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim();
    }
}