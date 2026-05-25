<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ page import="java.util.List" %>
        <%@ page import="com.club.model.ClassementStat" %>

            <!DOCTYPE html>
            <html lang="fr">

            <head>
                <meta charset="UTF-8">
                <title>Classement des communes</title>
                <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
            </head>

            <body style="background-color: white; color: black; margin: 0; font-family: Arial, sans-serif;">

                <div style="width: 100%; max-width: 1200px; margin: auto; padding: 30px;">

                    <h2 style="text-align: center;">Classement des communes par licenciés</h2>

                    <% List<ClassementStat> classement =
                        (List<ClassementStat>) request.getAttribute("classement");

                            String error = (String) request.getAttribute("error");
                            %>

                            <% if (error !=null) { %>
                                <p style="color: red; text-align: center;">
                                    <%= error %>
                                </p>
                                <% } %>

                                    <% if (classement !=null && !classement.isEmpty()) { %>

                                        <h3 style="text-align: center; margin-top: 30px;">Podium</h3>

                                        <div
                                            style="display: flex; justify-content: center; gap: 20px; flex-wrap: wrap; margin: 30px 0;">

                                            <% for (int i=0; i < classement.size() && i < 3; i++) { ClassementStat
                                                stat=classement.get(i); String medal=i==0 ? "🥇" : i==1 ? "🥈" : "🥉" ;
                                                %>

                                                <div
                                                    style="width: 260px; border: 1px solid #ddd; border-radius: 10px; padding: 20px; text-align: center; box-shadow: 0 4px 8px rgba(0,0,0,0.1);">
                                                    <div style="font-size: 40px;">
                                                        <%= medal %>
                                                    </div>
                                                    <h3>
                                                        <%= stat.getCommune() %>
                                                    </h3>
                                                    <p>
                                                        <strong>Code commune :</strong>
                                                        <%= stat.getCodeCommune() %>
                                                    </p>
                                                    <p style="font-size: 24px; font-weight: bold;">
                                                        <%= stat.getTotalLicencies() %> licenciés
                                                    </p>
                                                </div>

                                                <% } %>

                                        </div>

                                        <h3 style="text-align: center;">Top 10 des communes</h3>

                                        <div style="width: 100%; max-width: 900px; margin: auto;">
                                            <canvas id="classementChart"></canvas>
                                        </div>

                                        <h3 style="text-align: center; margin-top: 40px;">Classement détaillé</h3>

                                        <div style="overflow-x: auto;">
                                            <table style="width: 100%; border-collapse: collapse; margin-top: 20px;">
                                                <tr style="background-color: #f2f2f2;">
                                                    <th style="padding: 10px; border: 1px solid #ddd;">Rang</th>
                                                    <th style="padding: 10px; border: 1px solid #ddd;">Code commune</th>
                                                    <th style="padding: 10px; border: 1px solid #ddd;">Commune</th>
                                                    <th style="padding: 10px; border: 1px solid #ddd;">Total licenciés
                                                    </th>
                                                </tr>

                                                <% int rang=1; for (ClassementStat stat : classement) { %>

                                                    <tr>
                                                        <td
                                                            style="padding: 10px; border: 1px solid #ddd; text-align: center;">
                                                            <%= rang++ %>
                                                        </td>
                                                        <td style="padding: 10px; border: 1px solid #ddd;">
                                                            <%= stat.getCodeCommune() %>
                                                        </td>
                                                        <td style="padding: 10px; border: 1px solid #ddd;">
                                                            <%= stat.getCommune() %>
                                                        </td>
                                                        <td
                                                            style="padding: 10px; border: 1px solid #ddd; font-weight: bold;">
                                                            <%= stat.getTotalLicencies() %>
                                                        </td>
                                                    </tr>

                                                    <% } %>
                                            </table>
                                        </div>

                                        <% StringBuilder labelsBuilder=new StringBuilder(); StringBuilder
                                            dataBuilder=new StringBuilder(); for (int i=0; i < classement.size() && i <
                                            10; i++) { ClassementStat stat=classement.get(i); if (i> 0) {
                                            labelsBuilder.append(",");
                                            dataBuilder.append(",");
                                            }

                                            String commune = stat.getCommune();
                                            if (commune == null) {
                                            commune = "";
                                            }

                                            commune = commune
                                            .replace("\\", "\\\\")
                                            .replace("\"", "\\\"")
                                            .replace("\n", " ")
                                            .replace("\r", " ");

                                            labelsBuilder.append("\"").append(commune).append("\"");
                                            dataBuilder.append(stat.getTotalLicencies());
                                            }
                                            %>

                                            <script>
                                                const labels = [<%= labelsBuilder.toString() %>];
                                                const data = [<%= dataBuilder.toString() %>];

                                                const ctx = document.getElementById("classementChart");

                                                new Chart(ctx, {
                                                    type: "bar",
                                                    data: {
                                                        labels: labels,
                                                        datasets: [{
                                                            label: "Nombre de licenciés",
                                                            data: data
                                                        }]
                                                    },
                                                    options: {
                                                        responsive: true,
                                                        plugins: {
                                                            legend: {
                                                                display: true
                                                            }
                                                        },
                                                        scales: {
                                                            y: {
                                                                beginAtZero: true
                                                            }
                                                        }
                                                    }
                                                });
                                            </script>

                                            <% } else { %>

                                                <p style="text-align: center; color: #666;">
                                                    Aucun classement disponible.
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