package com.club.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.club.dao.ClubDao;
import com.club.model.Club;

/**
 * Servlet de recherche de clubs sportifs.
 * Accessible à l'URL : /recherche
 */
@WebServlet(name = "RechercheServlet", urlPatterns = "/recherche")
public class RechercheServlet extends HttpServlet {

   private final ClubDao clubDao = new ClubDao();

   @Override
   protected void doGet(HttpServletRequest req, HttpServletResponse resp)
         throws ServletException, IOException {

      // 1. configuration des encodages AVANT toute opération (Règle absolue pour les
      // accents)
      req.setCharacterEncoding("UTF-8");
      resp.setCharacterEncoding("UTF-8");
      resp.setContentType("application/json; charset=UTF-8");
      resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");

      /* Récupération des paramètres */
      String q = req.getParameter("q");
      String region = req.getParameter("region");
      String fed = req.getParameter("fed");
      String latStr = req.getParameter("lat");
      String lonStr = req.getParameter("lon");

      // On accepte 'rayon' ou 'dist' pour éviter les pièges de nommage côté
      // JavaScript
      String rayonStr = req.getParameter("rayon");
      if (rayonStr == null) {
         rayonStr = req.getParameter("dist");
      }

      try {
         List<Club> clubs;

         /*
          * =====================================================
          * SI lat + lon + rayon sont fournis → recherche par rayon
          * SINON → recherche classique par texte/région/fédération
          * ======================================================
          */
         if (latStr != null && lonStr != null && rayonStr != null
               && !latStr.isEmpty() && !lonStr.isEmpty() && !rayonStr.isEmpty()) {

            double lat = Double.parseDouble(latStr);
            double lon = Double.parseDouble(lonStr);
            double rayon = Double.parseDouble(rayonStr);
            clubs = clubDao.rechercherParRayon(lat, lon, rayon, fed);

         } else {
            clubs = clubDao.rechercher(q, region, fed);
         }

         /* Construction du JSON */
         StringBuilder json = new StringBuilder("[");

         for (int i = 0; i < clubs.size(); i++) {
            Club club = clubs.get(i);

            String commune = echapper(club.getCommune());
            String region2 = echapper(club.getRegion());
            String federation = echapper(club.getLibelleFederation());
            String codeFed = echapper(club.getCodeFederation());
            String codeCommune = echapper(club.getCodeCommune());

            json.append("{")
                  .append("\"codeCommune\":\"").append(codeCommune).append("\",")
                  .append("\"commune\":\"").append(commune).append("\",")
                  .append("\"region\":\"").append(region2).append("\",")
                  .append("\"codeFederation\":\"").append(codeFed).append("\",")
                  .append("\"libelleFederation\":\"").append(federation).append("\",")
                  .append("\"totalActifs\":").append(club.getTotalActifs()).append(",")
                  .append("\"totalGeneral\":").append(club.getTotalGeneral()).append(",")
                  .append("\"totalFemmes\":").append(club.getTotalFemmes()).append(",")
                  .append("\"totalHommes\":").append(club.getTotalHommes()).append(",")
                  /* Total licenciés = H + F */
                  .append("\"totalLicencies\":").append(club.getTotalFemmes() + club.getTotalHommes()).append(",")
                  .append("\"latitude\":").append(club.getLatitude()).append(",")
                  .append("\"longitude\":").append(club.getLongitude())
                  .append("}");

            if (i < clubs.size() - 1) {
               json.append(",");
            }
         }

         json.append("]");

         try (PrintWriter out = resp.getWriter()) {
            out.print(json.toString());
            out.flush();
         }

      } catch (Exception e) {
         resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
         try (PrintWriter out = resp.getWriter()) {
            out.print("{\"erreur\":\"Erreur lors de la recherche : "
                  + echapper(e.getMessage()) + "\"}");
            out.flush();
         }
         log("Erreur RechercheServlet", e);
      }
   }

   /* Echapper les caractères spéciaux JSON */
   private String echapper(String valeur) {
      if (valeur == null)
         return "";

      return valeur
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\n", "\\n")
            .replace("\r", "\\r");
   }
}