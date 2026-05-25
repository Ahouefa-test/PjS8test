package com.club.controller;

import com.club.dao.ClubOrganisationDAO;
import com.club.dao.ClubPublicationDAO;
import com.club.model.ClubOrganisation;
import com.club.model.ClubPublication;
import com.club.model.User;
import com.club.util.DbUtil;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "GestionPublicationServlet", urlPatterns = "/gestion-publication")
public class GestionPublicationServlet extends HttpServlet {

    private static final String VIEW_FORM = "/WEB-INF/views/edit_publication.jsp";
    private static final String VIEW_CONFIRMATION = "/WEB-INF/views/confirmation_publication.jsp";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    // ------------------------------------------------------------------ GET --
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        User currentUser = getUtilisateurConnecte(req);
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/connexion.html");
            return;
        }

        try (Connection connection = DbUtil.getConnection()) {

            // Récupère l'organisation liée au responsable connecté
            ClubOrganisationDAO orgDao = new ClubOrganisationDAO(connection);
            ClubOrganisation org = orgDao.findByPresidentId((int) currentUser.getId());

            if (org == null) {
                req.setAttribute("currentUser", currentUser);
                req.setAttribute("error", "Aucun club associé à votre compte.");
                req.getRequestDispatcher(VIEW_FORM).forward(req, resp);
                return;
            }

            req.setAttribute("organisation", org);
            req.setAttribute("currentUser", currentUser);
            req.getRequestDispatcher(VIEW_FORM).forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Erreur lors du chargement.");
            req.getRequestDispatcher(VIEW_FORM).forward(req, resp);
        }
    }

    // ----------------------------------------------------------------- POST --
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        User currentUser = getUtilisateurConnecte(req);
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/connexion.html");
            return;
        }

        try (Connection connection = DbUtil.getConnection()) {

            int clubId = Integer.parseInt(req.getParameter("idClub"));
            String type = req.getParameter("typePublication");
            String titre = req.getParameter("titre");
            String corps = req.getParameter("corps");

            ClubPublication pub = new ClubPublication();
            pub.setClubId(clubId);
            pub.setAuteurUtilisateurId((int) currentUser.getId());
            pub.setTypePublication(type);
            pub.setTitre(titre);
            pub.setCorps(corps);

            if ("EVENEMENT".equals(type)) {
                String debut = req.getParameter("debutEvenement");
                String fin = req.getParameter("finEvenement");
                if (debut != null && !debut.isBlank())
                    pub.setDebutEvenement(LocalDateTime.parse(debut, FORMATTER));
                if (fin != null && !fin.isBlank())
                    pub.setFinEvenement(LocalDateTime.parse(fin, FORMATTER));
            }

            if ("COTISATION".equals(type)) {
                String montant = req.getParameter("montantFrais");
                String libelle = req.getParameter("libelleFrais");
                if (montant != null && !montant.isBlank())
                    pub.setMontantFrais(new BigDecimal(montant));
                pub.setLibelleFrais(libelle);
                pub.setDevise("EUR");
            }

            ClubPublicationDAO dao = new ClubPublicationDAO(connection);
            boolean succes = dao.save(pub);

            if (succes) {
                resp.sendRedirect(req.getContextPath()
                        + "/confirmation-publication?idClub=" + clubId);
            } else {
                req.setAttribute("error", "Erreur lors de la sauvegarde. Veuillez réessayer.");
                req.getRequestDispatcher(VIEW_FORM).forward(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Erreur inattendue : " + e.getMessage());
            req.getRequestDispatcher(VIEW_FORM).forward(req, resp);
        }
    }

    private User getUtilisateurConnecte(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        if (session == null)
            return null;
        return (User) session.getAttribute("currentUser");
    }
}
