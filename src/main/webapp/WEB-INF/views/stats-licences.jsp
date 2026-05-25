<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ page import="java.util.List" %>
        <%@ page import="com.club.model.LicenceStat" %>

            <!DOCTYPE html>
            <html lang="fr">

            <head>
                <meta charset="UTF-8">
                <title>Statistiques des licenciés</title>
            </head>

            <body
                style="background-color: white; color: black; display: flex; flex-direction: column; align-items: center; min-height: 100vh; margin: 0; font-family: Arial, sans-serif;">

                <div style="width: 100%; max-width: 1100px; padding: 20px;">

                    <h2 style="text-align: center;">Statistiques des licenciés</h2>

                    <form action="${pageContext.request.contextPath}/stats-licences" method="GET"
                        style="margin-bottom: 20px; border: 1px solid #ddd; padding: 15px; border-radius: 8px;">

                        <input type="text" name="code_commune" placeholder="Code commune"
                            value="${code_commune != null ? code_commune : ''}"
                            style="width: 30%; padding: 10px; margin-right: 10px;">

                        <input type="text" name="code_federation" placeholder="Code fédération"
                            value="${code_federation != null ? code_federation : ''}"
                            style="width: 30%; padding: 10px; margin-right: 10px;">

                        <select name="sexe" style="width: 30%; padding: 10px;">
                            <option value="">Tous les genres</option>
                            <option value="H" ${sexe=='H' ? 'selected' : '' }>Hommes</option>
                            <option value="F" ${sexe=='F' ? 'selected' : '' }>Femmes</option>
                        </select>

                        <button type="submit"
                            style="width: 100%; margin-top: 10px; padding: 12px; background-color: #FFF44F; border: none; font-weight: bold; cursor: pointer; border-radius: 4px;">
                            Rechercher
                        </button>
                    </form>

                    <% List<LicenceStat> stats = (List<LicenceStat>) request.getAttribute("stats");
                            String error = (String) request.getAttribute("error");
                            Boolean rechercheEffectuee = (Boolean) request.getAttribute("rechercheEffectuee");
                            %>

                            <% if (error !=null) { %>
                                <p style="color: red; text-align: center;">
                                    <%= error %>
                                </p>
                                <% } %>

                                    <% if (rechercheEffectuee !=null && rechercheEffectuee) { %>

                                        <div style="overflow-x: auto;">
                                            <table style="width: 100%; border-collapse: collapse;">
                                                <tr style="background-color: #f2f2f2;">
                                                    <th style="padding: 10px; border: 1px solid #ddd;">ID</th>
                                                    <th style="padding: 10px; border: 1px solid #ddd;">Code commune</th>
                                                    <th style="padding: 10px; border: 1px solid #ddd;">Code fédération
                                                    </th>
                                                    <th style="padding: 10px; border: 1px solid #ddd;">Sexe</th>
                                                    <th style="padding: 10px; border: 1px solid #ddd;">Tranche d’âge
                                                    </th>
                                                    <th style="padding: 10px; border: 1px solid #ddd;">Nombre</th>
                                                </tr>

                                                <% if (stats !=null && !stats.isEmpty()) { for (LicenceStat stat :
                                                    stats) { %>
                                                    <tr>
                                                        <td style="padding: 10px; border: 1px solid #ddd;">
                                                            <%= stat.getId() %>
                                                        </td>
                                                        <td style="padding: 10px; border: 1px solid #ddd;">
                                                            <%= stat.getCodeCommune() %>
                                                        </td>
                                                        <td style="padding: 10px; border: 1px solid #ddd;">
                                                            <%= stat.getCodeFederation() %>
                                                        </td>
                                                        <td style="padding: 10px; border: 1px solid #ddd;">
                                                            <%= stat.getSexe() %>
                                                        </td>
                                                        <td style="padding: 10px; border: 1px solid #ddd;">
                                                            <%= stat.getTrancheAge() %>
                                                        </td>
                                                        <td style="padding: 10px; border: 1px solid #ddd;">
                                                            <%= stat.getNombre() %>
                                                        </td>
                                                    </tr>
                                                    <% } } else { %>
                                                        <tr>
                                                            <td colspan="6"
                                                                style="padding: 15px; border: 1px solid #ddd; text-align: center;">
                                                                Aucun résultat à afficher.
                                                            </td>
                                                        </tr>
                                                        <% } %>
                                            </table>
                                        </div>

                                        <% } else { %>

                                            <p style="text-align: center; color: #666; margin-top: 30px;">
                                                Veuillez saisir un critère de recherche.
                                            </p>

                                            <% } %>

                                                <p style="margin-top: 30px; text-align: center;">
                                                    <a href="${pageContext.request.contextPath}/elu"
                                                        style="color: #007bff; text-decoration: none; font-weight: bold;">
                                                        Retour à l’espace élu
                                                    </a>
                                                </p>

                </div>

            </body>

            </html>