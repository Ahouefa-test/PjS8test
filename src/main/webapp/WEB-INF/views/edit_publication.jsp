<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Nouvelle publication</title>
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
            <h1>Nouvelle publication — <c:out value="${organisation.nomOfficiel}"/></h1>
        </c:when>
        <c:otherwise>
            <h1>Nouvelle publication</h1>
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
    <form action="${pageContext.request.contextPath}/gestion-publication" method="post">

        <input type="hidden" name="idClub" value="${organisation.id}">

        <div class="form-group">
            <label for="typePublication">Type de publication</label>
            <select id="typePublication" name="typePublication" onchange="afficherChamps(this.value)">
                <option value="NEWS">Actualité</option>
                <option value="EVENEMENT">Événement</option>
                <option value="COTISATION">Cotisation</option>
            </select>
        </div>

        <div class="form-group">
            <label for="titre">Titre</label>
            <input type="text" id="titre" name="titre" required
                   placeholder="Titre de la publication">
        </div>

        <div class="form-group">
            <label for="corps">Contenu</label>
            <textarea id="corps" name="corps" rows="6"
                      placeholder="Décrivez votre actualité, événement ou cotisation..."></textarea>
        </div>

        <div id="champsEvenement" style="display:none;">
            <div class="form-group">
                <label for="debutEvenement">Date de début</label>
                <input type="datetime-local" id="debutEvenement" name="debutEvenement">
            </div>
            <div class="form-group">
                <label for="finEvenement">Date de fin</label>
                <input type="datetime-local" id="finEvenement" name="finEvenement">
            </div>
        </div>

        <div id="champsCotisation" style="display:none;">
            <div class="form-group">
                <label for="libelleFrais">Libellé (ex : Adhésion adulte)</label>
                <input type="text" id="libelleFrais" name="libelleFrais"
                       placeholder="Ex : Adhésion adulte saison 2025-2026">
            </div>
            <div class="form-group">
                <label for="montantFrais">Montant (€)</label>
                <input type="number" id="montantFrais" name="montantFrais"
                       step="0.01" min="0" placeholder="Ex : 120.00">
            </div>
        </div>

        <div class="form-actions">
            <button type="submit" class="btn btn-primary">Publier</button>
            <a href="${pageContext.request.contextPath}/gestion-club"
               class="btn btn-secondary">Retour au club</a>
        </div>

    </form>
    </c:if>
</div>

<script>
    function afficherChamps(type) {
        document.getElementById('champsEvenement').style.display  = (type === 'EVENEMENT')  ? 'block' : 'none';
        document.getElementById('champsCotisation').style.display = (type === 'COTISATION') ? 'block' : 'none';
    }
</script>

</body>
</html>
