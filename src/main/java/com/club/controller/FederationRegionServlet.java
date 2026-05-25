package com.club.controller;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

import com.club.dao.FederationDAO;
import com.club.model.Federation;
import com.club.util.DbUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "FederationRegionServlet", urlPatterns = "/AffichageFederations")
public class FederationRegionServlet extends HttpServlet {

    private static final String VIEW_FEDERATIONS_REGION = "/WEB-INF/views/AffichageFederations.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String region = req.getParameter("region");

        try (Connection connection = DbUtil.getConnection()) {

            FederationDAO federationDAO = new FederationDAO(connection);
            List<Federation> federations;

            if (region != null && !region.trim().isEmpty()) {
                federations = federationDAO.getFederationsByRegion(region.trim());
            } else {
                federations = federationDAO.getAllFederations();
            }

            req.setAttribute("federations", federations);
            req.setAttribute("region", region);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Erreur lors du chargement des fédérations.");
        }

        req.getRequestDispatcher(VIEW_FEDERATIONS_REGION).forward(req, resp);
    }
}