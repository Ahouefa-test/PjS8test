package com.club.dao;

import com.club.model.ClubPublication;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClubPublicationDAO {

    private Connection connection;

    public ClubPublicationDAO(Connection connection) {
        this.connection = connection;
    }

    /**
     * Insère une nouvelle publication.
     * Retourne true si l'insertion a réussi.
     */
    public boolean save(ClubPublication pub) {

        String sql = """
                INSERT INTO club_publications
                    (club_id, type_publication, titre, corps,
                     debut_evenement, fin_evenement,
                     montant_frais, devise, libelle_frais,
                     publie_le, statut, auteur_utilisateur_id)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, NOW(), 'PUBLISHED', ?)
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt   (1, pub.getClubId());
            ps.setString(2, pub.getTypePublication());
            ps.setString(3, pub.getTitre());
            ps.setString(4, pub.getCorps());

            if (pub.getDebutEvenement() != null)
                ps.setTimestamp(5, Timestamp.valueOf(pub.getDebutEvenement()));
            else
                ps.setNull(5, Types.TIMESTAMP);

            if (pub.getFinEvenement() != null)
                ps.setTimestamp(6, Timestamp.valueOf(pub.getFinEvenement()));
            else
                ps.setNull(6, Types.TIMESTAMP);

            if (pub.getMontantFrais() != null)
                ps.setBigDecimal(7, pub.getMontantFrais());
            else
                ps.setNull(7, Types.DECIMAL);

            ps.setString(8, pub.getDevise() != null ? pub.getDevise() : "EUR");
            ps.setString(9, pub.getLibelleFrais());
            ps.setInt   (10, pub.getAuteurUtilisateurId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Récupère toutes les publications d'un club, triées par date décroissante.
     */
    public List<ClubPublication> findByClubId(int clubId) {

        String sql = """
                SELECT * FROM club_publications
                WHERE club_id = ?
                ORDER BY publie_le DESC
                """;

        List<ClubPublication> publications = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, clubId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ClubPublication pub = new ClubPublication();
                    pub.setId                 (rs.getInt      ("id"));
                    pub.setClubId             (rs.getInt      ("club_id"));
                    pub.setTypePublication    (rs.getString   ("type_publication"));
                    pub.setTitre              (rs.getString   ("titre"));
                    pub.setCorps              (rs.getString   ("corps"));
                    pub.setMontantFrais       (rs.getBigDecimal("montant_frais"));
                    pub.setDevise             (rs.getString   ("devise"));
                    pub.setLibelleFrais       (rs.getString   ("libelle_frais"));
                    pub.setStatut             (rs.getString   ("statut"));
                    pub.setAuteurUtilisateurId(rs.getInt      ("auteur_utilisateur_id"));

                    Timestamp debut = rs.getTimestamp("debut_evenement");
                    if (debut != null) pub.setDebutEvenement(debut.toLocalDateTime());

                    Timestamp fin = rs.getTimestamp("fin_evenement");
                    if (fin != null) pub.setFinEvenement(fin.toLocalDateTime());

                    publications.add(pub);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return publications;
    }
}
