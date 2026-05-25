package com.club.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import com.club.model.Club;
import com.club.util.DbUtil;

/**
 * DAO pour les clubs sportifs.
 * Un marqueur par ville — toutes fédérations regroupées.
 */
public class ClubDao {

    private Club mapResultSet(ResultSet rs) throws SQLException {
        Club club = new Club();
        club.setCodeCommune(rs.getString("code_commune"));
        club.setCommune(rs.getString("commune"));
        club.setRegion(rs.getString("region"));
        club.setCodeFederation(rs.getString("code_federation"));
        club.setLibelleFederation(rs.getString("libelle_federation"));
        club.setTotalActifs(rs.getInt("total_actifs"));
        club.setTotalGeneral(rs.getInt("total_general"));
        club.setLatitude(rs.getDouble("latitude"));
        club.setLongitude(rs.getDouble("longitude"));
        club.setTotalFemmes(rs.getInt("total_femmes"));
        club.setTotalHommes(rs.getInt("total_hommes"));
        return club;
    }

    /*
     * =====================================================
     * RECHERCHE PRINCIPALE — Un marqueur par ville
     * Regroupe toutes les fédérations par commune.
     * Modifié pour extraire la latitude/longitude de geographies.
     * ======================================================
     */
    public List<Club> rechercher(String q, String region, String codeFed) throws SQLException {

        StringBuilder sql = new StringBuilder(
                "SELECT " +
                        "    g.code_commune, " +
                        "    g.commune, " +
                        "    g.region, " +
                        "    '' AS code_federation, " +
                        "    'Toutes fédérations' AS libelle_federation, " +
                        "    SUM(cs.total_actifs) AS total_actifs, " +
                        "    SUM(cs.total_general) AS total_general, " +
                        "    g.latitude, " + // Ciblage de g.latitude au lieu de r.latitude
                        "    g.longitude, " + // Ciblage de g.longitude au lieu de r.longitude
                        "    COALESCE(SUM(CASE WHEN ls.sexe = 'F' THEN ls.nombre ELSE 0 END), 0) AS total_femmes, " +
                        "    COALESCE(SUM(CASE WHEN ls.sexe = 'H' THEN ls.nombre ELSE 0 END), 0) AS total_hommes " +
                        "FROM club_stats cs " +
                        "JOIN geographies g ON cs.code_commune = g.code_commune " +
                        "JOIN federations f ON cs.code_federation = f.code_federation " +
                        "LEFT JOIN licence_stats ls ON cs.code_commune = ls.code_commune " +
                        "    AND cs.code_federation = ls.code_federation " +
                        "WHERE 1=1 ");

        List<Object> params = new ArrayList<>();

        if (q != null && !q.trim().isEmpty()) {
            sql.append("AND g.commune LIKE ? ");
            params.add("%" + q.trim() + "%");
        }

        if (region != null && !region.trim().isEmpty()) {
            sql.append("AND g.region = ? ");
            params.add(region.trim());
        }

        if (codeFed != null && !codeFed.trim().isEmpty()) {
            sql.append("AND cs.code_federation = ? ");
            params.add(codeFed.trim());
        }

        /* Un seul marqueur par ville */
        sql.append("GROUP BY g.code_commune, g.commune, g.region, g.latitude, g.longitude ");
        sql.append("LIMIT 100");

        List<Club> clubs = new ArrayList<>();

        try (Connection conn = DbUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    clubs.add(mapResultSet(rs));
                }
            }
        }

        return clubs;
    }

    /*
     * =====================================================
     * RECHERCHE PAR RAYON GÉOGRAPHIQUE (Haversine)
     * Utilise g.latitude et g.longitude de la table geographies.
     * ======================================================
     */
    public List<Club> rechercherParRayon(double lat, double lon,
            double rayonKm, String codeFed) throws SQLException {

        String sqlStr = "SELECT " +
                "    g.code_commune, g.commune, g.region, " +
                "    '' AS code_federation, " +
                "    'Toutes fédérations' AS libelle_federation, " +
                "    SUM(cs.total_actifs) AS total_actifs, " +
                "    SUM(cs.total_general) AS total_general, " +
                "    g.latitude, g.longitude, " + // Utilisation des coordonnées de la commune
                "    COALESCE(SUM(CASE WHEN ls.sexe = 'F' THEN ls.nombre ELSE 0 END), 0) AS total_femmes, " +
                "    COALESCE(SUM(CASE WHEN ls.sexe = 'H' THEN ls.nombre ELSE 0 END), 0) AS total_hommes, " +
                "    (6371 * ACOS(" +
                "        COS(RADIANS(?)) * COS(RADIANS(g.latitude)) * " +
                "        COS(RADIANS(g.longitude) - RADIANS(?)) + " +
                "        SIN(RADIANS(?)) * SIN(RADIANS(g.latitude))" +
                "    )) AS distance_km " +
                "FROM club_stats cs " +
                "JOIN geographies g ON cs.code_commune = g.code_commune " +
                "JOIN federations f ON cs.code_federation = f.code_federation " +
                "LEFT JOIN licence_stats ls ON cs.code_commune = ls.code_commune " +
                "    AND cs.code_federation = ls.code_federation " +
                "WHERE 1=1 ";

        List<Object> params = new ArrayList<>();
        params.add(lat);
        params.add(lon);
        params.add(lat);

        if (codeFed != null && !codeFed.trim().isEmpty()) {
            sqlStr += "AND cs.code_federation = ? ";
            params.add(codeFed.trim());
        }

        sqlStr += "GROUP BY g.code_commune, g.commune, g.region, g.latitude, g.longitude " +
                "HAVING distance_km <= ? " +
                "ORDER BY distance_km ASC " +
                "LIMIT 100";

        params.add(rayonKm);

        List<Club> clubs = new ArrayList<>();

        try (Connection conn = DbUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sqlStr)) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    clubs.add(mapResultSet(rs));
                }
            }
        }

        return clubs;
    }

    /*
     * =====================================================
     * LISTE DE TOUTES LES FÉDÉRATIONS
     * ======================================================
     */
    public List<String[]> listerFederations() throws SQLException {
        String sql = "SELECT code_federation, libelle_federation " +
                "FROM federations " +
                "ORDER BY libelle_federation ASC";

        List<String[]> federations = new ArrayList<>();

        try (Connection conn = DbUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                federations.add(new String[] {
                        rs.getString("code_federation"),
                        rs.getString("libelle_federation")
                });
            }
        }

        return federations;
    }

    /*
     * =====================================================
     * MÉTHODE POUR INSÉRER UN NOUVEAU CLUB (Admin)
     * ======================================================
     */
    public boolean insertNewClubByAdmin(String nom, String tel, String site, String codeCommuneCible, String fed, String slug) throws SQLException {
        String sql = "INSERT INTO clubs (nom, telephone, site_web, code_commune, code_federation, slug) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nom);
            ps.setString(2, tel);
            ps.setString(3, site);
            ps.setString(4, codeCommuneCible);
            ps.setString(5, fed);
            ps.setString(6, slug);

            return ps.executeUpdate() > 0;
        }
    }

    /*
     * =====================================================
     * MÉTHODE POUR METTRE À JOUR UN CLUB (Admin)
     * ======================================================
     */
    public boolean updateClubProfileByAdmin(long clubId, String nom, String tel, String site, String codeCommuneCible, String fed) throws SQLException {
        String sql = "UPDATE clubs SET nom = ?, telephone = ?, site_web = ?, code_commune = ?, code_federation = ? WHERE id = ?";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nom);
            ps.setString(2, tel);
            ps.setString(3, site);
            ps.setString(4, codeCommuneCible);
            ps.setString(5, fed);
            ps.setLong(6, clubId);

            return ps.executeUpdate() > 0;
        }
    }

    /*
     * =====================================================
     * MÉTHODE POUR RÉCUPÉRER LES CLUBS PAR PAGE (Pagination)
     * ======================================================
     */
    public Vector<Vector<Object>> getClubsParPage(int pageNumber, int pageSize, String searchNom, String searchRegion, String searchFederation) throws SQLException {
        Vector<Vector<Object>> data = new Vector<>();

        StringBuilder sql = new StringBuilder(
            "SELECT c.id, c.nom, c.telephone, c.site_web, g.commune, g.region, f.libelle_federation " +
            "FROM clubs c " +
            "LEFT JOIN geographies g ON c.code_commune = g.code_commune " +
            "LEFT JOIN federations f ON c.code_federation = f.code_federation " +
            "WHERE 1=1 "
        );

        List<Object> params = new ArrayList<>();

        if (searchNom != null && !searchNom.trim().isEmpty()) {
            sql.append("AND c.nom LIKE ? ");
            params.add("%" + searchNom + "%");
        }

        if (searchRegion != null && !searchRegion.trim().isEmpty()) {
            sql.append("AND g.region = ? ");
            params.add(searchRegion);
        }

        if (searchFederation != null && !searchFederation.trim().isEmpty()) {
            sql.append("AND c.code_federation = ? ");
            params.add(searchFederation);
        }

        sql.append("LIMIT ? OFFSET ?");
        int offset = (pageNumber - 1) * pageSize;
        params.add(pageSize);
        params.add(offset);

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Vector<Object> row = new Vector<>();
                    row.add(rs.getLong("id"));
                    row.add(rs.getString("nom"));
                    row.add(rs.getString("telephone"));
                    row.add(rs.getString("site_web"));
                    row.add(rs.getString("commune"));
                    row.add(rs.getString("region"));
                    row.add(rs.getString("libelle_federation"));
                    data.add(row);
                }
            }
        }

        return data;
    }

    /*
     * =====================================================
     * MÉTHODE POUR COMPTER LE NOMBRE TOTAL DE CLUBS
     * ======================================================
     */
    public int getTotalCount(String searchNom, String searchRegion, String searchFederation) throws SQLException {
        StringBuilder sql = new StringBuilder(
            "SELECT COUNT(*) as total FROM clubs c " +
            "LEFT JOIN geographies g ON c.code_commune = g.code_commune " +
            "LEFT JOIN federations f ON c.code_federation = f.code_federation " +
            "WHERE 1=1 "
        );

        List<Object> params = new ArrayList<>();

        if (searchNom != null && !searchNom.trim().isEmpty()) {
            sql.append("AND c.nom LIKE ? ");
            params.add("%" + searchNom + "%");
        }

        if (searchRegion != null && !searchRegion.trim().isEmpty()) {
            sql.append("AND g.region = ? ");
            params.add(searchRegion);
        }

        if (searchFederation != null && !searchFederation.trim().isEmpty()) {
            sql.append("AND c.code_federation = ? ");
            params.add(searchFederation);
        }

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        }

        return 0;
    }
}