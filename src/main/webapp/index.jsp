<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">

<head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Accueil - Bibliothèque</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <!-- Font Awesome -->
    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

</head>

<body>

    <!-- Navigation -->
    <header class="navbar">

        <h2>
            <i class="fa-solid fa-book-open" aria-hidden="true"></i>
            Bibliothèque
        </h2>

        <nav>

            <a href="${pageContext.request.contextPath}/">
                Accueil
            </a>

            <c:choose>

                <c:when test="${not empty sessionScope.lecteur}">

                    <a href="${pageContext.request.contextPath}/prive/livres">
                        Catalogue
                    </a>

                    <a href="${pageContext.request.contextPath}/prive/panier">
                        Mon panier
                    </a>
                    <a href="${pageContext.request.contextPath}/prive/emprunts">

                        <i class="fa-solid fa-book-bookmark"></i>
                        Mes emprunts

                    </a>

                </c:when>

                <c:otherwise>

                    <a href="${pageContext.request.contextPath}/connexion.jsp">
                        Connexion
                    </a>

                    <a href="${pageContext.request.contextPath}/inscription.jsp"
                       class="nav-register">
                        S'inscrire
                    </a>

                </c:otherwise>

            </c:choose>

        </nav>

    </header>

    <!-- Hero Section -->
    <main class="hero">

        <div class="hero-content">

            <h1>
                Découvrez le plaisir
                <span>de la lecture.</span>
            </h1>

            <p>
                Explorez notre collection de livres,
                découvrez de nouveaux auteurs et
                empruntez vos ouvrages en toute simplicité.
            </p>

            <div class="hero-actions">

                <c:choose>

                    <c:when test="${not empty sessionScope.lecteur}">

                        <a class="btn-primary"
                           href="${pageContext.request.contextPath}/prive/livres">

                            <i class="fa-solid fa-book-open"
                               aria-hidden="true"></i>

                            Explorer le catalogue

                        </a>

                    </c:when>

                    <c:otherwise>

                        <a class="btn-primary"
                           href="${pageContext.request.contextPath}/inscription.jsp">

                            Créer un compte

                            <i class="fa-solid fa-arrow-right"
                               aria-hidden="true"></i>

                        </a>

                        <a class="btn-secondary"
                           href="${pageContext.request.contextPath}/connexion.jsp">

                            Se connecter

                        </a>

                    </c:otherwise>

                </c:choose>

            </div>

        </div>

        <div class="hero-image">

            <img src="${pageContext.request.contextPath}/images/library.png"
                 alt="Intérieur chaleureux d'une bibliothèque">

        </div>

    </main>

    <!-- Footer -->
    <footer class="footer">

        <p>
            Bibliothèque |
            Université Anténor Firmin
        </p>

        <p>Développé par Eva.dev</p>

    </footer>

</body>

</html>