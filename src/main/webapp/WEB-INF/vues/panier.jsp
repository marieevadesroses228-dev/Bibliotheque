<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Mon panier - Bibliothèque</title>
    <a href="${pageContext.request.contextPath}/prive/emprunts">

        <i class="fa-solid fa-book-bookmark"></i>
        Mes emprunts

    </a>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

          <link rel="stylesheet"
                href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>

<body>

    <!-- Navigation -->
    <header class="navbar">

        <h2>Bibliothèque</h2>

        <nav>

            <a href="${pageContext.request.contextPath}/prive/livres">
                Catalogue
            </a>

            <a href="${pageContext.request.contextPath}/prive/panier">
                Mon panier
            </a>

            <form action="${pageContext.request.contextPath}/deconnexion"
                  method="post">

                <button type="submit" class="btn-logout">
                    Déconnexion
                </button>

            </form>

        </nav>

    </header>

    <!-- Contenu principal -->
    <main class="container">

        <h1>Mon panier d'emprunt</h1>

        <p>
            Lecteur :
            <strong>
                <c:out value="${sessionScope.lecteur.nom}"/>
            </strong>
        </p>

        <!-- Message de succès -->
        <c:if test="${not empty succes}">

            <div class="alert alert-success">
                <c:out value="${succes}"/>
            </div>

        </c:if>

        <!-- Message d'erreur -->
        <c:if test="${not empty erreur}">

            <div class="alert alert-error">
                <c:out value="${erreur}"/>
            </div>

        </c:if>

        <!-- Vérification du panier -->
        <c:choose>

            <c:when test="${empty livresPanier}">

                <div class="empty-state">

                    <h2>Votre panier est vide</h2>

                    <p>Ajoutez des livres depuis le catalogue.</p>

                    <a class="btn-primary"
                       href="${pageContext.request.contextPath}/prive/livres">
                        Consulter le catalogue
                    </a>

                </div>

            </c:when>

            <c:otherwise>

                <div class="table-container">

                    <table>

                        <thead>

                            <tr>
                                <th>N°</th>
                                <th>Titre</th>
                                <th>Auteur</th>
                                <th>Disponibilité</th>
                                <th>Action</th>
                            </tr>

                        </thead>

                        <tbody>

                            <c:forEach var="livre"
                                       items="${livresPanier}"
                                       varStatus="status">

                                <tr>

                                    <td>${status.count}</td>

                                    <td>
                                        <c:out value="${livre.titre}"/>
                                    </td>

                                    <td>
                                        <c:out value="${livre.auteur}"/>
                                    </td>

                                    <td>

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

                                    </td>

                                    <td>

                                        <form action="${pageContext.request.contextPath}/prive/panier"
                                              method="post">

                                            <input type="hidden"
                                                   name="action"
                                                   value="retirer">

                                            <input type="hidden"
                                                   name="id"
                                                   value="${livre.id}">

                                            <button type="submit"
                                                    class="btn-retirer">
                                                Retirer
                                            </button>

                                        </form>

                                    </td>

                                </tr>

                            </c:forEach>

                        </tbody>

                    </table>

                </div>

                <!-- Actions du panier -->
                <div class="panier-actions">

                    <a class="btn-secondary"
                       href="${pageContext.request.contextPath}/prive/livres">
                        Continuer la sélection
                    </a>

                    <form action="${pageContext.request.contextPath}/prive/panier"
                          method="post">

                        <input type="hidden"
                               name="action"
                               value="valider">

                        <button type="submit" class="btn-primary">
                            Valider l'emprunt
                        </button>

                    </form>

                </div>

            </c:otherwise>

        </c:choose>

    </main>

</body>

</html>