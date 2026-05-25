<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <title>Connexion - Club</title>
</head>
<body style="background-color: white; color: black; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; font-family: Arial, sans-serif;">

<div class="form-container" style="width: 100%; max-width: 400px; padding: 20px; border: 1px solid #ddd; border-radius: 8px; box-shadow: 0 4px 8px rgba(0,0,0,0.1);">
    <h2 style="text-align: center;">Connexion</h2>

    <c:if test="${loginError}">
        <p style="color: red; font-size: 0.8em; text-align: center;">Email ou mot de passe incorrect.</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/login" method="post">
        <input type="email" name="email" placeholder="Email" required
               style="width: 100%; margin-bottom: 15px; padding: 10px; box-sizing: border-box; border: 1px solid #ccc; border-radius: 4px;">
        <div style="position: relative; margin-bottom: 10px;">
            <input type="password" id="login-password" name="password" placeholder="Mot de passe" required
                   style="width: 100%; padding: 10px; box-sizing: border-box; border: 1px solid #ccc; border-radius: 4px;">
            <i class="fa-solid fa-eye" id="togglePassword"
               style="position: absolute; right: 10px; top: 12px; cursor: pointer; color: #666;"></i>
        </div>
        <button type="submit" style="width: 100%; padding: 12px; background-color: #FFF44F; border: none; font-weight: bold; cursor: pointer; margin-top: 10px; border-radius: 4px;">
            Se connecter
        </button>
    </form>

    <p style="margin-top: 20px; text-align: center; font-size: 0.9em;">
        <a href="${pageContext.request.contextPath}/register" style="color: #007bff; text-decoration: none; font-weight: bold;">Créer un compte</a>
        <br><br>
        <a href="${pageContext.request.contextPath}/connexion.html" style="color: #666;">Page statique connexion</a>
    </p>
</div>

<script>
    document.querySelector('#togglePassword').addEventListener('click', function () {
        const p = document.querySelector('#login-password');
        const t = p.getAttribute('type') === 'password' ? 'text' : 'password';
        p.setAttribute('type', t);
        this.classList.toggle('fa-eye-slash');
    });
</script>
</body>
</html>
