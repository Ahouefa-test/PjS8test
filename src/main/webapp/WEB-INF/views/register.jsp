<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Inscription — Club</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="page-inscription">

<header class="inscription-header">
    <a href="${pageContext.request.contextPath}/mainPage.html" class="inscription-back">Accueil</a>
    <a href="${pageContext.request.contextPath}/connexion.html" class="inscription-link-secondary">Connexion</a>
</header>

<main class="inscription-main">
    <div class="inscription-panel">
        <h1>Créer un compte professionnel</h1>
        <c:if test="${not empty registerError}">
            <p class="alert alert-error" style="display:block;">Inscription impossible. Vérifiez les champs et le consentement RGPD.</p>
        </c:if>
        <form class="inscription-form" action="${pageContext.request.contextPath}/register" method="post">
            <label class="field-label" for="email">E-mail</label>
            <input type="email" id="email" name="email" required class="field-input" autocomplete="email">

            <label class="field-label" for="password">Mot de passe</label>
            <input type="password" id="password" name="password" required minlength="12" class="field-input" autocomplete="new-password">

            <label class="field-label" for="confirm">Confirmation</label>
            <input type="password" id="confirm" name="confirmPassword" required class="field-input" autocomplete="new-password">

            <label class="field-label" for="userType">Type de compte</label>
            <select id="userType" name="userType" required class="field-input field-select">
                <option value="" disabled selected>Choisir…</option>
                <option value="elu">Institution / élu</option>
                <option value="responsable_club">Club sportif</option>
            </select>

            <div class="rgpd-block">
                <label class="rgpd-label">
                    <input type="checkbox" name="acceptLegal" value="1" required class="rgpd-checkbox">
                    <span>J’accepte les <a href="${pageContext.request.contextPath}/mentions-legales.html" target="_blank" rel="noopener noreferrer">mentions légales</a>
                        et la <a href="${pageContext.request.contextPath}/confidentialite.html" target="_blank" rel="noopener noreferrer">politique de confidentialité</a>.</span>
                </label>
            </div>

            <button type="submit" class="btn-submit">Créer le compte</button>
        </form>
    </div>
</main>
</body>
</html>
