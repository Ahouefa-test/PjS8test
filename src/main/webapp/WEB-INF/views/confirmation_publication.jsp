<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Publication enregistrée</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css?v=20260517">
</head>
<body class="page-responsable">

<div class="container">
    <div class="confirmation-box">
        <h1>✅ Publication enregistrée !</h1>
        <p>Votre publication a bien été ajoutée et est visible par le grand public.</p>

        <div class="form-actions">
            <a href="${pageContext.request.contextPath}/gestion-publication?idClub=${param.idClub}"
               class="btn btn-secondary">Ajouter une autre publication</a>
            <a href="${pageContext.request.contextPath}/gestion-club"
               class="btn btn-primary">Retour au club</a>
        </div>
    </div>
</div>

</body>
</html>
