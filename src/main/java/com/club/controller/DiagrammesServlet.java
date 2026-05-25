package com.club.controller;

import com.club.util.DbUtil;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "DiagrammesServlet", urlPatterns = "/diagrammes")
public class DiagrammesServlet extends HttpServlet {

    private static final String VIEW_DIAGRAMMES = "/WEB-INF/views/diagrammes.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int totalHommes = 0;
        int totalFemmes = 0;
        int totalLicencies = 0;

        try (Connection connection = DbUtil.getConnection()) {

            String sqlGenre = """
                        SELECT sexe, SUM(nombre) AS total
                        FROM licence_stats
                        GROUP BY sexe
                    """;

            try (PreparedStatement ps = connection.prepareStatement(sqlGenre);
                    ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    String sexe = rs.getString("sexe");
                    int total = rs.getInt("total");

                    if ("H".equals(sexe)) {
                        totalHommes = total;
                    } else if ("F".equals(sexe)) {
                        totalFemmes = total;
                    }
                }
            }

            totalLicencies = totalHommes + totalFemmes;

            req.setAttribute("totalHommes", totalHommes);
            req.setAttribute("totalFemmes", totalFemmes);
            req.setAttribute("totalLicencies", totalLicencies);

            req.getRequestDispatcher(VIEW_DIAGRAMMES).forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Erreur lors du chargement des diagrammes.");
            req.getRequestDispatcher(VIEW_DIAGRAMMES).forward(req, resp);
        }
    }
}