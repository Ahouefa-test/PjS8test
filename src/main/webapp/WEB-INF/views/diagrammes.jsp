<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>

    <!DOCTYPE html>
    <html lang="fr">

    <head>
        <meta charset="UTF-8">
        <title>Diagrammes statistiques</title>
        <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    </head>

    <body style="background-color: white; color: black; font-family: Arial, sans-serif; margin: 0; padding: 30px;">

        <h2 style="text-align: center;">Indicateurs statistiques</h2>

        <% Integer totalHommes=(Integer) request.getAttribute("totalHommes"); Integer totalFemmes=(Integer)
            request.getAttribute("totalFemmes"); Integer totalLicencies=(Integer)
            request.getAttribute("totalLicencies"); String error=(String) request.getAttribute("error"); if
            (totalHommes==null) totalHommes=0; if (totalFemmes==null) totalFemmes=0; if (totalLicencies==null)
            totalLicencies=0; %>

            <% if (error !=null) { %>
                <p style="color: red; text-align: center;">
                    <%= error %>
                </p>
                <% } %>

                    <div
                        style="display: flex; justify-content: center; gap: 20px; margin-bottom: 30px; flex-wrap: wrap;">

                        <div
                            style="border: 1px solid #ddd; padding: 20px; border-radius: 8px; width: 220px; text-align: center;">
                            <h3>Total licenciés</h3>
                            <p style="font-size: 26px; font-weight: bold;">
                                <%= totalLicencies %>
                            </p>
                        </div>

                        <div
                            style="border: 1px solid #ddd; padding: 20px; border-radius: 8px; width: 220px; text-align: center;">
                            <h3>Hommes</h3>
                            <p style="font-size: 26px; font-weight: bold;">
                                <%= totalHommes %>
                            </p>
                        </div>

                        <div
                            style="border: 1px solid #ddd; padding: 20px; border-radius: 8px; width: 220px; text-align: center;">
                            <h3>Femmes</h3>
                            <p style="font-size: 26px; font-weight: bold;">
                                <%= totalFemmes %>
                            </p>
                        </div>

                    </div>

                    <div style="width: 500px; max-width: 100%; margin: auto;">
                        <canvas id="genreChart"></canvas>
                    </div>

                    <script>
                        const totalHommes = Number("${totalHommes}");
                        const totalFemmes = Number("${totalFemmes}");

                        const ctx = document.getElementById("genreChart");

                        new Chart(ctx, {
                            type: "pie",
                            data: {
                                labels: ["Hommes", "Femmes"],
                                datasets: [{
                                    label: "Répartition par genre",
                                    data: [totalHommes, totalFemmes]
                                }]
                            },
                            options: {
                                responsive: true
                            }
                        });
                    </script>
                    <p style="margin-top: 30px; text-align: center;">
                        <a href="${pageContext.request.contextPath}/elu"
                            style="color: #007bff; text-decoration: none; font-weight: bold;">
                            Retour à l’espace élu
                        </a>
                    </p>

    </body>

    </html>