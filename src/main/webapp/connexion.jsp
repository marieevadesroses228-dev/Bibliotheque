<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Connexion - Bibliothèque</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <main class="auth-container">

        <div class="auth-card">

            <h1>Bibliothèque</h1>

            <h2>Connexion</h2>

            <p>Connectez-vous pour accéder à votre espace.</p>

            <!-- Message de succès -->
            <c:if test="${not empty sessionScope.succes}">

                <div class="alert alert-success">
                    <c:out value="${sessionScope.succes}"/>
                </div>

                <c:remove var="succes" scope="session"/>

            </c:if>

            <!-- Message d'erreur -->
            <c:if test="${not empty erreur}">

                <div class="alert alert-error">
                    <c:out value="${erreur}"/>
                </div>

            </c:if>

            <!-- Formulaire de connexion -->
            <form action="${pageContext.request.contextPath}/connexion"
                  method="post">

                <div class="form-group">

                    <label for="email">Adresse e-mail</label>

                    <input type="email"
                           id="email"
                           name="email"
                           value="<c:out value='${email != null ? email : cookie.emailSouvenir.value}'/>"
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

                <div class="remember-me">

                    <label>
                        <input type="checkbox" name="souvenir" value="oui">
                        Se souvenir de moi
                    </label>

                </div>

                <button type="submit" class="btn-primary">
                    Se connecter
                </button>

            </form>

            <p class="auth-footer">

                Vous n'avez pas de compte ?

                <a href="${pageContext.request.contextPath}/inscription.jsp">
                    S'inscrire
                </a>

            </p>

        </div>

    </main>

</body>
</html>