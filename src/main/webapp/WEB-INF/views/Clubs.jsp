<%@ page import="java.util.List" %>
<%@ page import="com.club.model.Club" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Clubs</title>
</head>

<body style="background-color: white; color: black; display: flex; flex-direction: column; align-items: center; min-height: 100vh; margin: 0; font-family: Arial, sans-serif;">

<div style="width: 100%; max-width: 1200px; padding: 20px;">

    <h2 style="text-align: center;">Statistiques des clubs</h2>

    <form action="${pageContext.request.contextPath}/clubs" method="GET"
          style="margin-bottom: 20px; border: 1px solid #ddd; padding: 15px; border-radius: 8px;">

        <input type="text" name="code_commune" placeholder="Code commune"
               style="width: 45%; padding: 10px; margin-right: 10px;">

        <input type="text" name="code_federation" placeholder="Code fédération"
               style="width: 45%; padding: 10px;">

        <button type="submit"
                style="width: 100%; margin-top: 10px; padding: 10px; background-color: #FFF44F; border: none; font-weight: bold;">
            Rechercher
        </button>
    </form>

    <%
        List<Club> clubs = (List<Club>) request.getAttribute("clubs");
    %>

    <div style="overflow-x: auto;">
        <table style="width: 100%; border-collapse: collapse;">
            <tr style="background-color: #f2f2f2;">
                <th style="padding: 10px; border: 1px solid #ddd;">ID</th>
                <th style="padding: 10px; border: 1px solid #ddd;">Total actifs</th>
                <th style="padding: 10px; border: 1px solid #ddd;">Total général</th>
                <th style="padding: 10px; border: 1px solid #ddd;">Actions</th>
            </tr>

            <%
                if (clubs != null) {
                    for (Club club : clubs) {
            %>
            <tr>
                <td style="padding: 10px; border: 1px solid #ddd;"><%= club.getId() %></td>
                <td style="padding: 10px; border: 1px solid #ddd;"><%= club.getTotal_actifs() %></td>
                <td style="padding: 10px; border: 1px solid #ddd;"><%= club.getTotal_general() %></td>

                <td style="padding: 10px; border: 1px solid #ddd; text-align: center;">
                    <a href="${pageContext.request.contextPath}/clubs?action=delete&id=<%= club.getId() %>"
                       style="color: red; text-decoration: none;">
                        Supprimer
                    </a>
                </td>
            </tr>
            <%
                    }
                }
            %>
        </table>
    </div>

    <h3 style="margin-top: 30px;">Ajouter une statistique club</h3>

    <form action="${pageContext.request.contextPath}/clubs" method="POST"
          style="border: 1px solid #ddd; padding: 15px; border-radius: 8px;">

        <input type="hidden" name="action" value="add">

        <input type="number" name="total_actifs" placeholder="Total actifs"
               style="width: 100%; padding: 10px; margin-bottom: 10px;">

        <input type="number" name="total_general" placeholder="Total général"
               style="width: 100%; padding: 10px; margin-bottom: 10px;">

        <button type="submit"
                style="width: 100%; padding: 12px; background-color: #FFF44F; border: none; font-weight: bold;">
            Ajouter
        </button>
    </form>

    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
        <p style="color: red; text-align: center;"><%= error %></p>
    <%
        }
    %>

</div>

</body>
</html>