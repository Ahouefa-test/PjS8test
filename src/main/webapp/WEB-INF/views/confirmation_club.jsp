<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Informations enregistrées</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css?v=20260517">
</head>
<body class="page-responsable">

<div class="container">
    <div class="confirmation-box">
        <h1>✅ Informations enregistrées !</h1>
        <p>Les informations de votre club ont bien été sauvegardées et sont visibles par le grand public.</p>

        <div class="form-actions">
            <a href="${pageContext.request.contextPath}/gestion-club"
               class="btn btn-secondary">Modifier à nouveau</a>
            <a href="${pageContext.request.contextPath}/gestion-publication?idClub=${param.idClub}"
               class="btn btn-primary">Gérer les publications</a>
        </div>
    </div>
</div>

</body>
</html>
