package com.club.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.club.dao.FederationDAO;
import com.club.model.Federation;
import com.club.util.DbUtil;

@WebServlet(name = "FederationServlet", urlPatterns = "/federations")
public class FederationServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String region = req.getParameter("region");

        try (Connection connection = DbUtil.getConnection()) {
            FederationDAO federationDAO = new FederationDAO(connection);
            List<Federation> federations;

            // Utilisation de la logique de ton ami !
            if (region != null && !region.trim().isEmpty()) {
                federations = federationDAO.getFederationsByRegion(region.trim());
            } else {
                federations = federationDAO.getAllFederations();
            }

            // Construction manuelle du JSON à partir des objets Federation
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < federations.size(); i++) {
                Federation fed = federations.get(i);
                String code = fed.getCode_federation();
                String libelle = fed.getLibelle_federation();

                if (code == null)
                    code = "";
                if (libelle != null) {
                    libelle = libelle.replace("\"", "\\\""); // Sécurité guillemets
                } else {
                    libelle = "";
                }

                json.append("{\"code\":\"").append(code).append("\",")
                        .append("\"libelle\":\"").append(libelle).append("\"}");

                if (i < federations.size() - 1) {
                    json.append(",");
                }
            }
            json.append("]");

            try (PrintWriter out = resp.getWriter()) {
                out.print(json.toString());
            }
        } catch (Exception e) {
            resp.setStatus(500);
            try (PrintWriter out = resp.getWriter()) {
                out.print("{\"erreur\":\"" + e.getMessage() + "\"}");
            }
        }
    }
}