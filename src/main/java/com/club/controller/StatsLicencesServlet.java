package com.club.controller;

import com.club.dao.LicenceStatDAO;
import com.club.model.LicenceStat;
import com.club.util.DbUtil;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "StatsLicencesServlet", urlPatterns = "/stats-licences")
public class StatsLicencesServlet extends HttpServlet {

    private static final String VIEW_STATS = "/WEB-INF/views/stats-licences.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String codeCommune = req.getParameter("code_commune");
        String codeFederation = req.getParameter("code_federation");
        String sexe = req.getParameter("sexe");

        try (Connection connection = DbUtil.getConnection()) {

            LicenceStatDAO dao = new LicenceStatDAO(connection);

            List<LicenceStat> stats = null;

            boolean rechercheEffectuee = (codeCommune != null && !codeCommune.trim().isEmpty())
                    || (codeFederation != null && !codeFederation.trim().isEmpty())
                    || (sexe != null && !sexe.trim().isEmpty());

            if (rechercheEffectuee) {
                stats = dao.rechercherLicencies(codeCommune, codeFederation, sexe);
            }

            req.setAttribute("rechercheEffectuee", rechercheEffectuee);

            req.setAttribute("stats", stats);
            req.setAttribute("code_commune", codeCommune);
            req.setAttribute("code_federation", codeFederation);
            req.setAttribute("sexe", sexe);

            req.getRequestDispatcher(VIEW_STATS).forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Erreur lors du chargement des statistiques de licenciés.");
            req.getRequestDispatcher(VIEW_STATS).forward(req, resp);
        }
    }
}