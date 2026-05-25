<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Accueil - Club</title>
</head>
<body style="font-family: Arial, sans-serif; max-width: 640px; margin: 40px auto;">
<h1>Bienvenue</h1>
<c:if test="${not empty user}">
    <p>Email : <c:out value="${user.email}"/></p>
    <p>Type : <c:out value="${user.userType}"/></p>
    <p>Id : <c:out value="${user.id}"/></p>
</c:if>
<p><a href="${pageContext.request.contextPath}/logout">Déconnexion</a></p>
</body>
</html>
