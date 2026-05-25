package com.club.dao;

import com.club.model.Federation;
import com.club.model.Club;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FederationDAO {

    private Connection connection;

    public FederationDAO(Connection connection) {
        this.connection = connection;
    }

    public void ajouterFederation(Federation federation) {
        String sql = "INSERT INTO federations (code_federation, libelle_federation) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, federation.getCode_federation());
            ps.setString(2, federation.getLibelle_federation());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Federation getFederationById(int id) {
        String sql = "SELECT * FROM federations WHERE id = ?";
        Federation federation = null;
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                federation = new Federation(
                        rs.getInt("id"),
                        rs.getString("code_federation"),
                        rs.getString("libelle_federation"));

                List<Club> clubs = getClubsByFederationCode(federation.getCode_federation());
                federation.setClubs(clubs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return federation;
    }

    public List<Federation> getAllFederations() {
        List<Federation> federations = new ArrayList<>();
        String sql = "SELECT code_federation, libelle_federation FROM federations ORDER BY libelle_federation ASC";
        try (PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Federation federation = new Federation(
                        0,
                        rs.getString("code_federation"),
                        rs.getString("libelle_federation"));
                federations.add(federation);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return federations;
    }

    public void modifierFederation(Federation federation) {
        String sql = "UPDATE federations SET code_federation = ?, libelle_federation = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, federation.getCode_federation());
            ps.setString(2, federation.getLibelle_federation());
            ps.setInt(3, federation.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Club> getClubsByFederationCode(String codeFederation) {
        List<Club> clubs = new ArrayList<>();
        String sql = "SELECT * FROM club_stats WHERE code_federation = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, codeFederation);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Club club = new Club(
                        rs.getInt("id"),
                        rs.getString("code_commune"),
                        null,
                        null,
                        rs.getString("code_federation"),
                        null,
                        rs.getInt("total_actifs"),
                        rs.getInt("total_general"),
                        0.0,
                        0.0,
                        0,
                        0);
                clubs.add(club);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clubs;
    }

    public List<Federation> getFederationsByRegion(String region) {
        List<Federation> federations = new ArrayList<>();
        String sql = "SELECT DISTINCT f.code_federation, f.libelle_federation " +
                "FROM federations f " +
                "JOIN club_stats cs ON f.code_federation = cs.code_federation " +
                "JOIN geographies g ON cs.code_commune = g.code_commune " +
                "WHERE g.region = ? " +
                "ORDER BY f.libelle_federation ASC";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, region);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Federation fed = new Federation(
                        0,
                        rs.getString("code_federation"),
                        rs.getString("libelle_federation"));
                federations.add(fed);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return federations;
    }
}