<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ page import="com.club.dao.ClubDao, java.util.List" %>
        <!DOCTYPE html>
        <html lang="fr">

        <head>
            <meta charset="UTF-8">
            <title>Clubs du Sport - Recherche</title>
            <link rel="stylesheet" href="style.css">
        </head>

        <body>
            <h1>Rechercher un Club Sportif</h1>

            <form action="recherche" method="get">
                <input type="text" name="q" placeholder="Commune ou mot-clé...">

                <select name="codeFed">
                    <option value="">-- Toutes les fédérations --</option>
                    <% try { ClubDao dao=new ClubDao(); List<String[]> federations = dao.listerFederations();
                        for (String[] fed : federations) {
                        %>
                        <option value="<%= fed[0] %>">
                            <%= fed[1] %>
                        </option>
                        <% } } catch (Exception e) { out.println("<option>Erreur chargement</option>");
                            }
                            %>
                </select>

                <button type="submit">Rechercher</button>
            </form>

            <br />
            <a href="rep_club.html">Voir la carte interactive</a>
        </body>

        </html>