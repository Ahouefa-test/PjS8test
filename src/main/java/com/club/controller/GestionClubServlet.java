package com.club.controller;

import com.club.dao.ClubDetailsDAO;
import com.club.dao.ClubOrganisationDAO;
import com.club.model.ClubDetails;
import com.club.model.ClubOrganisation;
import com.club.model.User;
import com.club.util.DbUtil;

import java.io.IOException;
import java.sql.Connection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "GestionClubServlet", urlPatterns = "/gestion-club")
public class GestionClubServlet extends HttpServlet {

    private static final String VIEW_EDIT = "/WEB-INF/views/edit_club.jsp";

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
            //ClubOrganisation org = orgDao.findByPresidentId((int) currentUser.getId());
            String role = currentUser.getUserType();

            ClubOrganisation org;

            if ("ADMIN".equals(role)) {
                // L’admin choisit un club via ?idClub=xxx
                String idClubParam = req.getParameter("idClub");
                if (idClubParam == null) {
                    req.setAttribute("error", "Aucun club sélectionné.");
                    req.getRequestDispatcher(VIEW_EDIT).forward(req, resp);
                    return;
                }
                int idClub = Integer.parseInt(idClubParam);
                org = orgDao.findById(idClub);
            } else {
                // Responsable club
                org = orgDao.findByPresidentId((int) currentUser.getId());
            }

            if (org == null) {
                req.setAttribute("currentUser", currentUser);
                req.setAttribute("error", "Aucun club associé à votre compte.");
                req.getRequestDispatcher(VIEW_EDIT).forward(req, resp);
                return;
            }

            // Récupère les détails du club
            ClubDetailsDAO detailsDao = new ClubDetailsDAO(connection);
            ClubDetails details = detailsDao.findByClubId(org.getId());

            if (details == null) {
                details = new ClubDetails();
                details.setIdClub(org.getId());
            }

            req.setAttribute("organisation", org);
            req.setAttribute("clubDetails", details);
            req.setAttribute("currentUser", currentUser);
            req.getRequestDispatcher(VIEW_EDIT).forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Erreur lors du chargement des informations.");
            req.getRequestDispatcher(VIEW_EDIT).forward(req, resp);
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

            int idClub = Integer.parseInt(req.getParameter("idClub"));

            ClubDetails details = new ClubDetails(
                    idClub,
                    req.getParameter("description"),
                    req.getParameter("horaires"),
                    req.getParameter("telephone"),
                    req.getParameter("siteWeb"),
                    req.getParameter("equipements"));

            ClubDetailsDAO dao = new ClubDetailsDAO(connection);
            boolean succes = dao.saveDetails(details);

            if (succes) {
                resp.sendRedirect(req.getContextPath()
                        + "/confirmation-club?idClub=" + idClub);
            } else {
                req.setAttribute("error", "Erreur lors de la sauvegarde. Veuillez réessayer.");
                req.setAttribute("clubDetails", details);
                req.getRequestDispatcher(VIEW_EDIT).forward(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Erreur inattendue : " + e.getMessage());
            req.getRequestDispatcher(VIEW_EDIT).forward(req, resp);
        }
    }

    private User getUtilisateurConnecte(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        if (session == null)
            return null;
        return (User) session.getAttribute("currentUser");
    }
}
