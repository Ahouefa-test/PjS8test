<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mon Club — Informations</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css?v=20260517">
</head>
<body class="page-responsable">

<div class="navbar">
    <span>Connecté en tant que : <strong><c:out value="${currentUser.email}"/></strong></span>
    <a href="${pageContext.request.contextPath}/logout">Se déconnecter</a>
</div>

<div class="container">

    <c:choose>
        <c:when test="${not empty organisation}">
            <h1>Informations du club : <c:out value="${organisation.nomOfficiel}"/></h1>
        </c:when>
        <c:otherwise>
            <h1>Informations du club</h1>
        </c:otherwise>
    </c:choose>

    <c:if test="${not empty error}">
        <div class="alert alert-error">
            <p>${error}</p>
        </div>
    </c:if>

    <c:if test="${empty organisation}">
        <p class="form-hint">Votre compte responsable n'est pas encore rattaché à un club en base de données.</p>
    </c:if>

    <c:if test="${not empty organisation}">
    <form action="${pageContext.request.contextPath}/gestion-club" method="post">

        <input type="hidden" name="idClub" value="${organisation.id}">

        <div class="form-group">
            <label for="description">Description du club</label>
            <textarea id="description" name="description" rows="5"
                      placeholder="Présentez votre club..."><c:out value="${clubDetails.description}"/></textarea>
        </div>

        <div class="form-group">
            <label for="horaires">Horaires</label>
            <textarea id="horaires" name="horaires" rows="4"
                      placeholder="Ex : Lundi 18h-20h, Mercredi 14h-17h..."><c:out value="${clubDetails.horaires}"/></textarea>
        </div>

        <div class="form-group">
            <label for="telephone">Téléphone</label>
            <input type="tel" id="telephone" name="telephone"
                   value="<c:out value='${clubDetails.telephone}'/>"
                   placeholder="Ex : 06 12 34 56 78">
        </div>

        <div class="form-group">
            <label for="siteWeb">Site web</label>
            <input type="url" id="siteWeb" name="siteWeb"
                   value="<c:out value='${clubDetails.siteWeb}'/>"
                   placeholder="https://www.monclub.fr">
        </div>

        <div class="form-group">
            <label for="equipements">Équipements disponibles</label>
            <textarea id="equipements" name="equipements" rows="3"
                      placeholder="Ex : Vestiaires, parking, buvette..."><c:out value="${clubDetails.equipements}"/></textarea>
        </div>

        <div class="form-actions">
            <button type="submit" class="btn btn-primary">Enregistrer</button>
            <a href="${pageContext.request.contextPath}/gestion-publication?idClub=${organisation.id}"
               class="btn btn-secondary">Gérer les publications</a>
        </div>

    </form>
    </c:if>
</div>

</body>
</html>
