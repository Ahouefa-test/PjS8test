<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ page import="com.club.model.Elu" %>

        <!DOCTYPE html>
        <html lang="fr">

        <head>
            <meta charset="UTF-8">
            <title>Espace Élu</title>
            <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
        </head>

        <body
            style="background-color: white; color: black; display: flex; flex-direction: column; justify-content: center; align-items: center; min-height: 100vh; margin: 0; font-family: Arial, sans-serif;">

            <div
                style="flex: 1; display: flex; align-items: center; justify-content: center; width: 100%; padding: 40px 0;">
                <div
                    style="width: 100%; max-width: 800px; padding: 20px; border: 1px solid #ddd; border-radius: 8px; box-shadow: 0 4px 8px rgba(0,0,0,0.1);">

                    <h2 style="text-align: center;">Espace Élu</h2>

                    <% Elu elu=(Elu) request.getAttribute("elu"); %>

                        <% if (elu !=null) { %>

                            <div style="margin-top: 20px;">
                                <p><strong>Identifiant :</strong>
                                    <%= elu.getIdentifiant() %>
                                </p>
                                <p><strong>Rôle :</strong>
                                    <%= elu.getRole() %>
                                </p>
                                <p><strong>Institution :</strong>
                                    <%= elu.getInstitution() %>
                                </p>
                            </div>

                            <hr style="margin: 30px 0;">

                            <h3 style="text-align: center;">Fonctionnalités</h3>

                            <div style="display: flex; flex-direction: column; gap: 10px; margin-top: 20px;">

                                <a href="${pageContext.request.contextPath}/stats-licences"
                                    style="padding: 12px; background-color: #FFF44F; text-align: center; text-decoration: none; font-weight: bold; border-radius: 4px;">
                                    Consulter les licenciés
                                </a>

                                <a href="${pageContext.request.contextPath}/classement"
                                    style="padding: 12px; background-color: #FFF44F; text-align: center; text-decoration: none; font-weight: bold; border-radius: 4px;">
                                    Voir le classement
                                </a>

                                <a href="${pageContext.request.contextPath}/diagrammes"
                                    style="padding: 12px; background-color: #FFF44F; text-align: center; text-decoration: none; font-weight: bold; border-radius: 4px;">
                                    Visualiser les statistiques
                                </a>

                                <a href="${pageContext.request.contextPath}/export"
                                    style="padding: 12px; background-color: #FFF44F; text-align: center; text-decoration: none; font-weight: bold; border-radius: 4px;">
                                    Exporter les données
                                </a>

                            </div>

                            <% } else { %>

                                <p style="color: red; text-align: center;">
                                    Accès refusé. Vous n'êtes pas un élu.
                                </p>

                                <% } %>

                                    <p style="margin-top: 30px; text-align: center;">
                                        <a href="${pageContext.request.contextPath}/home"
                                            style="color: #007bff; text-decoration: none; font-weight: bold;">
                                            Retour à l’accueil
                                        </a>
                                        <br><br>
                                        <a href="${pageContext.request.contextPath}/logout" style="color: #666;">
                                            Déconnexion
                                        </a>
                                    </p>

                </div>
            </div>

            <footer
                style="width: 100%; text-align: center; font-size: 0.85em; color: #555; padding: 20px; background-color: #f9f9f9; border-top: 1px solid #ddd;">
                <p>&copy; 2026 - Projet ESIGELEC | Clubs de Sport</p>
            </footer>

        </body>

        </html>