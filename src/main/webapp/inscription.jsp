<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Inscription - Bibliothèque</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <main class="auth-container">

        <div class="auth-card">

            <h1>Bibliothèque</h1>

            <h2>Créer un compte</h2>

            <p>Inscrivez-vous pour accéder au catalogue.</p>

            <!-- Message d'erreur -->
            <c:if test="${not empty erreur}">
                <div class="alert alert-error">
                    <c:out value="${erreur}"/>
                </div>
            </c:if>

            <!-- Formulaire d'inscription -->
            <form action="${pageContext.request.contextPath}/inscription"
                  method="post">

                <div class="form-group">

                    <label for="nom">Nom complet</label>

                    <input type="text"
                           id="nom"
                           name="nom"
                           value="<c:out value='${nom}'/>"
                           placeholder="Votre nom complet"
                           required>

                </div>

                <div class="form-group">

                    <label for="email">Adresse e-mail</label>

                    <input type="email"
                           id="email"
                           name="email"
                           value="<c:out value='${email}'/>"
                           placeholder="Votre adresse e-mail"
                           required>

                </div>

                <div class="form-group">

                    <label for="motDePasse">Mot de passe</label>

                    <input type="password"
                           id="motDePasse"
                           name="motDePasse"
                           placeholder="Votre mot de passe"
                           required>

                </div>

                <button type="submit" class="btn-primary">
                    S'inscrire
                </button>

            </form>

            <p class="auth-footer">
                Vous avez déjà un compte ?

                <a href="${pageContext.request.contextPath}/connexion.jsp">
                    Se connecter
                </a>
            </p>

        </div>

    </main>

</body>
</html>