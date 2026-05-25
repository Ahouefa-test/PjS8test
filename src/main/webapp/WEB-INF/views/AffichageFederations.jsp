<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.club.model.Federation" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Fédérations par région</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>

<body style="background-color: white; color: black; display: flex; flex-direction: column; justify-content: center; align-items: center; min-height: 100vh; margin: 0; font-family: Arial, sans-serif;">

<div style="flex: 1; display: flex; align-items: center; justify-content: center; width: 100%; padding: 40px 0;">
    <div style="width: 100%; max-width: 950px; padding: 20px; border: 1px solid #ddd; border-radius: 8px; box-shadow: 0 4px 8px rgba(0,0,0,0.1);">

        <h2 style="text-align: center;">Affichage des fédérations par région</h2>

        <form action="${pageContext.request.contextPath}/AffichageFederations" method="GET" style="margin-bottom: 20px;">
            <select name="region" required
                    style="width: 100%; margin-bottom: 15px; padding: 10px; box-sizing: border-box; border: 1px solid #ccc; border-radius: 4px;">
                <option value="">-- Choisir une région --</option>
                <option value="Normandie">Normandie</option>
                <option value="Île-de-France">Île-de-France</option>
                <option value="Bretagne">Bretagne</option>
                <option value="Nouvelle-Aquitaine">Nouvelle-Aquitaine</option>
                <option value="Occitanie">Occitanie</option>
                <option value="Auvergne-Rhône-Alpes">Auvergne-Rhône-Alpes</option>
                <option value="Provence-Alpes-Côte d'Azur">Provence-Alpes-Côte d'Azur</option>
                <option value="Hauts-de-France">Hauts-de-France</option>
                <option value="Grand Est">Grand Est</option>
                <option value="Pays de la Loire">Pays de la Loire</option>
                <option value="Centre-Val de Loire">Centre-Val de Loire</option>
                <option value="Bourgogne-Franche-Comté">Bourgogne-Franche-Comté</option>
                <option value="Corse">Corse</option>
            </select>

            <button type="submit"
                    style="width: 100%; padding: 12px; background-color: #FFF44F; border: none; font-weight: bold; cursor: pointer; margin-top: 10px; border-radius: 4px;">
                Rechercher
            </button>
        </form>

        <%
            List<Federation> federations = (List<Federation>) request.getAttribute("federations");
            String regionChoisie = (String) request.getAttribute("region");
        %>

        <% if (regionChoisie != null && !regionChoisie.trim().isEmpty()) { %>
            <h3 style="text-align: center;">Région : <%= regionChoisie %></h3>
        <% } %>

        <% if (federations != null && !federations.isEmpty()) { %>

            <div style="overflow-x: auto;">
                <table style="width: 100%; border-collapse: collapse; margin-top: 20px;">
                    <thead>
                    <tr style="background-color: #f9f9f9;">
                        <th style="border: 1px solid #ddd; padding: 10px;">ID</th>
                        <th style="border: 1px solid #ddd; padding: 10px;">Code fédération</th>
                        <th style="border: 1px solid #ddd; padding: 10px;">Libellé fédération</th>
                    </tr>
                    </thead>

                    <tbody>
                    <% for (Federation federation : federations) { %>
                        <tr>
                            <td style="border: 1px solid #ddd; padding: 10px;"><%= federation.getId() %></td>
                            <td style="border: 1px solid #ddd; padding: 10px;"><%= federation.getCode_federation() %></td>
                            <td style="border: 1px solid #ddd; padding: 10px;"><%= federation.getLibelle_federation() %></td>
                        </tr>
                    <% } %>
                    </tbody>
                </table>
            </div>

        <% } else if (regionChoisie != null && !regionChoisie.trim().isEmpty()) { %>

            <p style="color: red; font-size: 0.9em; text-align: center;">
                Aucune fédération trouvée pour cette région.
            </p>

        <% } %>

        <p style="margin-top: 20px; text-align: center; font-size: 0.9em;">
            <a href="${pageContext.request.contextPath}/home" style="color: #007bff; text-decoration: none; font-weight: bold;">Retour à l’accueil</a>
            <br><br>
            <a href="${pageContext.request.contextPath}/logout" style="color: #666;">Déconnexion</a>
        </p>

    </div>
</div>

<footer style="width: 100%; text-align: center; font-size: 0.85em; color: #555; padding: 20px; background-color: #f9f9f9; border-top: 1px solid #ddd;">
    <p>&copy; 2026 - Projet ESIGELEC | Clubs de Sport</p>
    <p>
        <a href="${pageContext.request.contextPath}/mentions-legales.html" style="color: #007bff; text-decoration: none; font-weight: bold;">
            Mentions légales & Cookies
        </a>
    </p>
</footer>

</body>
</html>