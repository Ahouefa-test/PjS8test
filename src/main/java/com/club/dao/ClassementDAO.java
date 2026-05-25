package com.club.dao;

import com.club.model.ClassementStat;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClassementDAO {

    private Connection connection;

    public ClassementDAO(Connection connection) {
        this.connection = connection;
    }

    public List<ClassementStat> getClassementCommunes() {

        List<ClassementStat> classement = new ArrayList<>();

        String sql = """
                    SELECT
                        g.code_commune,
                        g.commune,
                        SUM(ls.nombre) AS total_licencies
                    FROM licence_stats ls
                    JOIN geographies g
                        ON ls.code_commune = g.code_commune
                    GROUP BY g.code_commune, g.commune
                    ORDER BY total_licencies DESC
                    LIMIT 50
                """;

        try (
                PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                ClassementStat stat = new ClassementStat(
                        rs.getString("code_commune"),
                        rs.getString("commune"),
                        rs.getInt("total_licencies"));

                classement.add(stat);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return classement;
    }
}