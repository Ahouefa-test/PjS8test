package com.club.dao;

import com.club.model.DashboardEluData;
import com.club.model.DashboardEluData.TopItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DashboardEluDAO {

    private Connection connection;

    public DashboardEluDAO(Connection connection) {
        this.connection = connection;
    }

    public DashboardEluData getDashboardData(String region, String commune, String federation, String genre) {

        DashboardEluData data = new DashboardEluData();
        federation = extractCodeFederation(federation);

        try {
            data.setRegionsDisponibles(getRegionsDisponibles());
            data.setCommunesDisponibles(getCommunesDisponibles(region));
            data.setFederationsDisponibles(getFederationsDisponibles(region, commune));

            String totalSql = """
                    SELECT COALESCE(SUM(ls.nombre), 0) AS total
                    FROM licence_stats ls
                    JOIN geographies g ON ls.code_commune = g.code_commune
                    WHERE (? IS NULL OR ? = '' OR g.region = ?)
                    AND (? IS NULL OR ? = '' OR g.commune = ?)
                    AND (? IS NULL OR ? = '' OR ls.code_federation = ?)
                    AND (? IS NULL OR ? = '' OR ls.sexe = ?)
                    """;

            try (PreparedStatement ps = connection.prepareStatement(totalSql)) {
                setFilterParams(ps, region, commune, federation, genre);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        data.setTotalLicencies(rs.getInt("total"));
                    }
                }
            }

            String hommesSql = """
                    SELECT COALESCE(SUM(ls.nombre), 0) AS total
                    FROM licence_stats ls
                    JOIN geographies g ON ls.code_commune = g.code_commune
                    WHERE ls.sexe = 'H'
                    AND (? IS NULL OR ? = '' OR g.region = ?)
                    AND (? IS NULL OR ? = '' OR g.commune = ?)
                    AND (? IS NULL OR ? = '' OR ls.code_federation = ?)
                    """;

            try (PreparedStatement ps = connection.prepareStatement(hommesSql)) {
                setFilterParamsSansGenre(ps, region, commune, federation);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        data.setTotalHommes(rs.getInt("total"));
                    }
                }
            }

            String femmesSql = """
                    SELECT COALESCE(SUM(ls.nombre), 0) AS total
                    FROM licence_stats ls
                    JOIN geographies g ON ls.code_commune = g.code_commune
                    WHERE ls.sexe = 'F'
                    AND (? IS NULL OR ? = '' OR g.region = ?)
                    AND (? IS NULL OR ? = '' OR g.commune = ?)
                    AND (? IS NULL OR ? = '' OR ls.code_federation = ?)
                    """;

            try (PreparedStatement ps = connection.prepareStatement(femmesSql)) {
                setFilterParamsSansGenre(ps, region, commune, federation);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        data.setTotalFemmes(rs.getInt("total"));
                    }
                }
            }

            String communesSql = """
                    SELECT COUNT(DISTINCT ls.code_commune) AS total
                    FROM licence_stats ls
                    JOIN geographies g ON ls.code_commune = g.code_commune
                    WHERE (? IS NULL OR ? = '' OR g.region = ?)
                    AND (? IS NULL OR ? = '' OR g.commune = ?)
                    AND (? IS NULL OR ? = '' OR ls.code_federation = ?)
                    AND (? IS NULL OR ? = '' OR ls.sexe = ?)
                    """;

            try (PreparedStatement ps = connection.prepareStatement(communesSql)) {
                setFilterParams(ps, region, commune, federation, genre);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        data.setNombreCommunes(rs.getInt("total"));
                    }
                }
            }

            String federationsSql = """
                    SELECT COUNT(DISTINCT ls.code_federation) AS total
                    FROM licence_stats ls
                    JOIN geographies g ON ls.code_commune = g.code_commune
                    WHERE (? IS NULL OR ? = '' OR g.region = ?)
                    AND (? IS NULL OR ? = '' OR g.commune = ?)
                    AND (? IS NULL OR ? = '' OR ls.code_federation = ?)
                    AND (? IS NULL OR ? = '' OR ls.sexe = ?)
                    """;

            try (PreparedStatement ps = connection.prepareStatement(federationsSql)) {
                setFilterParams(ps, region, commune, federation, genre);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        data.setNombreFederations(rs.getInt("total"));
                    }
                }
            }

            String ageDominantSql = """
                    SELECT ls.tranche_age, COALESCE(SUM(ls.nombre), 0) AS total
                    FROM licence_stats ls
                    JOIN geographies g ON ls.code_commune = g.code_commune
                    WHERE ls.tranche_age IS NOT NULL
                    AND (? IS NULL OR ? = '' OR g.region = ?)
                    AND (? IS NULL OR ? = '' OR g.commune = ?)
                    AND (? IS NULL OR ? = '' OR ls.code_federation = ?)
                    AND (? IS NULL OR ? = '' OR ls.sexe = ?)
                    GROUP BY ls.tranche_age
                    ORDER BY total DESC
                    LIMIT 1
                    """;

            try (PreparedStatement ps = connection.prepareStatement(ageDominantSql)) {
                setFilterParams(ps, region, commune, federation, genre);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        data.setTrancheAgeDominante(rs.getString("tranche_age"));
                    }
                }
            }

            data.setTopCommunes(getTopCommunes(region, commune, federation, genre));
            data.setTopRegions(getTopRegions(region, commune, federation, genre));
            data.setTopFederations(getTopFederations(region, commune, federation, genre));
            data.setRepartitionAges(getRepartitionAges(region, commune, federation, genre));

        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    private void setFilterParams(
            PreparedStatement ps,
            String region,
            String commune,
            String federation,
            String genre) throws Exception {

        ps.setString(1, region);
        ps.setString(2, region);
        ps.setString(3, region);

        ps.setString(4, commune);
        ps.setString(5, commune);
        ps.setString(6, commune);

        ps.setString(7, federation);
        ps.setString(8, federation);
        ps.setString(9, federation);

        ps.setString(10, genre);
        ps.setString(11, genre);
        ps.setString(12, genre);
    }

    private void setFilterParamsSansGenre(
            PreparedStatement ps,
            String region,
            String commune,
            String federation) throws Exception {

        ps.setString(1, region);
        ps.setString(2, region);
        ps.setString(3, region);

        ps.setString(4, commune);
        ps.setString(5, commune);
        ps.setString(6, commune);

        ps.setString(7, federation);
        ps.setString(8, federation);
        ps.setString(9, federation);
    }

    private List<String> getRegionsDisponibles() throws Exception {
        List<String> regions = new ArrayList<>();

        String sql = """
                SELECT DISTINCT region
                FROM geographies
                WHERE region IS NOT NULL
                AND region <> ''
                ORDER BY region
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                regions.add(rs.getString("region"));
            }
        }

        return regions;
    }

    private List<String> getCommunesDisponibles(String region) throws Exception {
        List<String> communes = new ArrayList<>();

        String sql = """
                SELECT DISTINCT g.commune
                FROM geographies g
                WHERE g.commune IS NOT NULL
                AND g.commune <> ''
                AND (? IS NULL OR ? = '' OR g.region = ?)
                ORDER BY g.commune
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, region);
            ps.setString(2, region);
            ps.setString(3, region);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    communes.add(rs.getString("commune"));
                }
            }
        }

        return communes;
    }

    private List<String> getFederationsDisponibles(String region, String commune) throws Exception {
        List<String> federations = new ArrayList<>();

        String sql = """
                SELECT DISTINCT
                    f.code_federation,
                    f.libelle_federation
                FROM licence_stats ls
                JOIN geographies g ON ls.code_commune = g.code_commune
                JOIN federations f ON ls.code_federation = f.code_federation
                WHERE (? IS NULL OR ? = '' OR g.region = ?)
                AND (? IS NULL OR ? = '' OR g.commune = ?)
                ORDER BY f.libelle_federation
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, region);
            ps.setString(2, region);
            ps.setString(3, region);

            ps.setString(4, commune);
            ps.setString(5, commune);
            ps.setString(6, commune);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String code = rs.getString("code_federation");
                    String libelle = rs.getString("libelle_federation");

                    federations.add(code + " - " + libelle);
                }
            }
        }

        return federations;
    }

    private String extractCodeFederation(String federation) {
        if (federation == null || federation.isEmpty()) {
            return federation;
        }

        int index = federation.indexOf(" - ");

        if (index == -1) {
            return federation;
        }

        return federation.substring(0, index);
    }

    private List<TopItem> getTopCommunes(
            String region,
            String commune,
            String federation,
            String genre) throws Exception {

        federation = extractCodeFederation(federation);

        List<TopItem> topCommunes = new ArrayList<>();

        String sql = """
                SELECT g.commune AS label, COALESCE(SUM(ls.nombre), 0) AS total
                FROM licence_stats ls
                JOIN geographies g ON ls.code_commune = g.code_commune
                WHERE (? IS NULL OR ? = '' OR g.region = ?)
                AND (? IS NULL OR ? = '' OR g.commune = ?)
                AND (? IS NULL OR ? = '' OR ls.code_federation = ?)
                AND (? IS NULL OR ? = '' OR ls.sexe = ?)
                GROUP BY g.commune
                ORDER BY total DESC
                LIMIT 10
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            setFilterParams(ps, region, commune, federation, genre);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    topCommunes.add(new TopItem(rs.getString("label"), rs.getInt("total")));
                }
            }
        }

        return topCommunes;
    }

    private List<TopItem> getTopRegions(
            String region,
            String commune,
            String federation,
            String genre) throws Exception {

        federation = extractCodeFederation(federation);

        List<TopItem> topRegions = new ArrayList<>();

        String sql = """
                SELECT g.region AS label, COALESCE(SUM(ls.nombre), 0) AS total
                FROM licence_stats ls
                JOIN geographies g ON ls.code_commune = g.code_commune
                WHERE g.region IS NOT NULL
                AND (? IS NULL OR ? = '' OR g.region = ?)
                AND (? IS NULL OR ? = '' OR g.commune = ?)
                AND (? IS NULL OR ? = '' OR ls.code_federation = ?)
                AND (? IS NULL OR ? = '' OR ls.sexe = ?)
                GROUP BY g.region
                ORDER BY total DESC
                LIMIT 10
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            setFilterParams(ps, region, commune, federation, genre);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    topRegions.add(new TopItem(rs.getString("label"), rs.getInt("total")));
                }
            }
        }

        return topRegions;
    }

    private List<TopItem> getTopFederations(
            String region,
            String commune,
            String federation,
            String genre) throws Exception {

        federation = extractCodeFederation(federation);

        List<TopItem> topFederations = new ArrayList<>();

        String sql = """
                SELECT f.libelle_federation AS label, COALESCE(SUM(ls.nombre), 0) AS total
                FROM licence_stats ls
                JOIN geographies g ON ls.code_commune = g.code_commune
                JOIN federations f ON ls.code_federation = f.code_federation
                WHERE (? IS NULL OR ? = '' OR g.region = ?)
                AND (? IS NULL OR ? = '' OR g.commune = ?)
                AND (? IS NULL OR ? = '' OR ls.code_federation = ?)
                AND (? IS NULL OR ? = '' OR ls.sexe = ?)
                GROUP BY ls.code_federation, f.libelle_federation
                ORDER BY total DESC
                LIMIT 10
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            setFilterParams(ps, region, commune, federation, genre);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    topFederations.add(new TopItem(rs.getString("label"), rs.getInt("total")));
                }
            }
        }

        return topFederations;
    }

    private List<TopItem> getRepartitionAges(
            String region,
            String commune,
            String federation,
            String genre) throws Exception {

        federation = extractCodeFederation(federation);

        List<TopItem> ages = new ArrayList<>();

        String sql = """
                SELECT ls.tranche_age AS label, COALESCE(SUM(ls.nombre), 0) AS total
                FROM licence_stats ls
                JOIN geographies g ON ls.code_commune = g.code_commune
                WHERE ls.tranche_age IS NOT NULL
                AND (? IS NULL OR ? = '' OR g.region = ?)
                AND (? IS NULL OR ? = '' OR g.commune = ?)
                AND (? IS NULL OR ? = '' OR ls.code_federation = ?)
                AND (? IS NULL OR ? = '' OR ls.sexe = ?)
                GROUP BY ls.tranche_age
                ORDER BY total DESC
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            setFilterParams(ps, region, commune, federation, genre);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ages.add(new TopItem(rs.getString("label"), rs.getInt("total")));
                }
            }
        }

        return ages;
    }
}