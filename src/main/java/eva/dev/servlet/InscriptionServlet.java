package eva.dev.servlet;

import eva.dev.dao.LecteurDAO;
import eva.dev.model.Lecteur;
import eva.dev.util.PasswordUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Locale;

    @WebServlet("/inscription")
    public class InscriptionServlet extends HttpServlet {

        private final LecteurDAO lecteurDAO = new LecteurDAO();

        @Override
        protected void doPost(HttpServletRequest request,
                              HttpServletResponse response)
                throws ServletException, IOException {

            request.setCharacterEncoding("UTF-8");

            // Récupération des données du formulaire
            String nom = request.getParameter("nom");
            String email = request.getParameter("email");
            String motDePasse = request.getParameter("motDePasse");

            // Normalisation des données
            nom = nom == null ? "" : nom.trim();
            email = email == null ? "" : email.trim();

            // Conservation des données saisies
            request.setAttribute("nom", nom);
            request.setAttribute("email", email);

            email = email.toLowerCase(Locale.ROOT);

            // Vérification des champs
            if (nom.isBlank() || email.isBlank() ||
                    motDePasse == null || motDePasse.isBlank()) {

                request.setAttribute("erreur",
                        "Tous les champs sont obligatoires.");

                request.getRequestDispatcher("/inscription.jsp")
                        .forward(request, response);

                return;
            }

            // Création du lecteur
            String motDePasseHash = PasswordUtils.hasher(motDePasse);

            Lecteur lecteur = new Lecteur(nom, email, motDePasseHash);

            // Vérification et enregistrement
            if (!lecteurDAO.ajouter(lecteur)) {

                request.setAttribute("erreur",
                        "Cette adresse e-mail existe déjà.");

                request.getRequestDispatcher("/inscription.jsp")
                        .forward(request, response);

                return;
            }

            // Message de confirmation en session
            request.getSession().setAttribute("succes",
                    "Inscription réussie ! Vous pouvez vous connecter.");

            // Redirection vers la connexion
            response.sendRedirect(
                    request.getContextPath() + "/connexion.jsp"
            );
        }
    }
