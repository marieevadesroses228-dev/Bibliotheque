<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">

<head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Mes emprunts - Bibliothèque</title>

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

            <a href="${pageContext.request.contextPath}/prive/emprunts"
               class="nav-active">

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

    <!-- Contenu principal -->
    <main class="container">

        <div class="catalogue-heading">

            <h1>Mes emprunts</h1>

            <p>
                Retrouvez tous les livres que vous avez empruntés.
            </p>

        </div>

        <c:choose>

            <%-- Aucun emprunt --%>
            <c:when test="${empty emprunts}">

                <div class="empty-state">

                    <i class="fa-solid fa-book-open emprunt-empty-icon"></i>

                    <h2>Aucun emprunt</h2>

                    <p>
                        Vous n'avez encore emprunté aucun livre.
                    </p>

                    <a href="${pageContext.request.contextPath}/prive/livres"
                       class="btn-primary">

                        Consulter le catalogue

                    </a>

                </div>

            </c:when>

            <%-- Listes des emprunts --%>
            <c:otherwise>

                <div class="emprunts-summary">

                    <i class="fa-solid fa-book-bookmark"></i>

                    <strong>${emprunts.size()}</strong>

                    livre(s) emprunté(s)

                </div>

                <div class="books-grid">

                    <c:forEach var="emprunt" items="${emprunts}">

                        <article class="book-card">

                            <!-- Couverture -->
                            <div class="book-cover">

                                <img src="${pageContext.request.contextPath}/images/livres/${emprunt.idLivre}.jpg"
                                     alt="<c:out value='${emprunt.titre}'/>"
                                     onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/images/library.png';">

                            </div>

                            <!-- Informations -->
                            <div class="book-content">

                                <span class="badge-emprunt-actif">

                                    <i class="fa-solid fa-circle-check"></i>
                                    <c:out value="${emprunt.statut}"/>

                                </span>

                                <h3>
                                    <c:out value="${emprunt.titre}"/>
                                </h3>

                                <p class="book-author">

                                    <c:out value="${emprunt.auteur}"/>

                                </p>

                                <div class="emprunt-date">

                                    <i class="fa-regular fa-calendar"></i>

                                    <div>

                                        <span>Date d'emprunt</span>

                                        <strong>
                                            <c:out value="${emprunt.dateFormatee}"/>
                                        </strong>

                                    </div>

                                </div>

                            </div>

                        </article>

                    </c:forEach>

                </div>

            </c:otherwise>

        </c:choose>

    </main>

</body>

</html>