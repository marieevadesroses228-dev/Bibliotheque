<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">

<head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Catalogue - Bibliothèque</title>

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
            <i class="fa-solid fa-book-open"></i>
            Bibliothèque
        </h2>

        <nav>

            <a href="${pageContext.request.contextPath}/prive/livres">
                <i class="fa-solid fa-book"></i>
                Catalogue
            </a>

            <a href="${pageContext.request.contextPath}/prive/panier">
                <i class="fa-solid fa-basket-shopping"></i>
                Mon panier
            </a>

            <a href="${pageContext.request.contextPath}/prive/emprunts">

                <i class="fa-solid fa-book-bookmark"></i>
                Mes emprunts

            </a>

            <form action="${pageContext.request.contextPath}/deconnexion"
                  method="post">

                <button type="submit" class="btn-logout">
                    <i class="fa-solid fa-right-from-bracket"></i>
                    Déconnexion
                </button>

            </form>

        </nav>

    </header>

    <!-- Catalogue -->
    <main class="container">

        <div class="catalogue-heading">

            <h1>
                Bonjour, <c:out value="${sessionScope.lecteur.nom}"/> !
            </h1>

            <h2>Catalogue des livres</h2>

            <p>
                Découvrez notre collection et sélectionnez
                vos prochaines lectures.
            </p>

        </div>

        <c:choose>

            <c:when test="${empty livres}">

                <div class="empty-state">

                    <i class="fa-solid fa-book-open"></i>

                    <h2>Aucun livre</h2>

                </div>

            </c:when>

            <c:otherwise>

                <div class="books-grid">

                    <c:forEach var="livre"
                               items="${livres}"
                               varStatus="status">

                        <article class="book-card">

                            <!-- Image du livre -->
                            <div class="book-cover">

                                <img src="${pageContext.request.contextPath}/images/livres/${livre.id}.jpg"
                                     alt="<c:out value='${livre.titre}'/>"
                                     onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/images/library.png';">

                                <span class="book-number">
                                    N° ${status.count}
                                </span>

                            </div>

                            <!-- Informations du livre -->
                            <div class="book-content">

                                <c:choose>

                                    <c:when test="${livre.disponible}">

                                        <span class="badge-disponible">
                                            Disponible
                                        </span>

                                    </c:when>

                                    <c:otherwise>

                                        <span class="badge-emprunte">
                                            Emprunté
                                        </span>

                                    </c:otherwise>

                                </c:choose>

                                <h3>
                                    <c:out value="${livre.titre}"/>
                                </h3>

                                <p class="book-author">
                                    <c:out value="${livre.auteur}"/>
                                </p>

                                <c:choose>

                                    <c:when test="${livre.disponible}">

                                        <form action="${pageContext.request.contextPath}/prive/panier"
                                              method="post">

                                            <input type="hidden"
                                                   name="action"
                                                   value="ajouter">

                                            <input type="hidden"
                                                   name="id"
                                                   value="${livre.id}">

                                            <button type="submit"
                                                    class="btn-ajouter">

                                                <i class="fa-solid fa-basket-shopping"></i>
                                                Ajouter au panier

                                            </button>

                                        </form>

                                    </c:when>

                                    <c:otherwise>

                                        <button class="btn-indisponible"
                                                disabled>

                                            <i class="fa-solid fa-lock"></i>
                                            Indisponible

                                        </button>

                                    </c:otherwise>

                                </c:choose>

                            </div>

                        </article>

                    </c:forEach>

                </div>

            </c:otherwise>

        </c:choose>

    </main>

</body>

</html>