package eva.dev.servlet;

import eva.dev.dao.LecteurDAO;
import eva.dev.model.Lecteur;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Locale;

@WebServlet("/connexion")
public class ConnexionServlet extends HttpServlet {

    private final LecteurDAO lecteurDAO = new LecteurDAO();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Récupération des données
        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");
        String souvenir = request.getParameter("souvenir");

        email = email == null ? "" :
                email.trim().toLowerCase(Locale.ROOT);

        request.setAttribute("email", email);

        // Vérification des champs
        if (email.isBlank() || motDePasse == null ||
                motDePasse.isBlank()) {

            request.setAttribute("erreur",
                    "Tous les champs sont obligatoires.");

            request.getRequestDispatcher("/connexion.jsp")
                    .forward(request, response);

            return;
        }

        // Authentification du lecteur
        Lecteur lecteur = lecteurDAO.authentifier(email, motDePasse);

        if (lecteur == null) {

            request.setAttribute("erreur",
                    "Adresse e-mail ou mot de passe incorrect.");

            request.getRequestDispatcher("/connexion.jsp")
                    .forward(request, response);

            return;
        }

        // Création et sécurisation de la session
        HttpSession session = request.getSession();

        request.changeSessionId();

        session.setAttribute("lecteur", lecteur);

        // Expiration après 15 minutes d'inactivité
        session.setMaxInactiveInterval(15 * 60);

        // Gestion du cookie
        Cookie cookie = new Cookie("emailSouvenir", "");

        cookie.setHttpOnly(true);
        cookie.setSecure(request.isSecure());
        cookie.setAttribute("SameSite", "Lax");

        cookie.setPath(request.getContextPath().isEmpty()
                ? "/" : request.getContextPath());

        // Conservation de l'email pendant 7 jours
        if ("oui".equals(souvenir) &&
                email.matches("[\\x21\\x23-\\x2B\\x2D-\\x3A\\x3C-\\x5B\\x5D-\\x7E]+")) {

            cookie.setValue(email);
            cookie.setMaxAge(7 * 24 * 60 * 60);

        } else {

            // Suppression du cookie
            cookie.setMaxAge(0);
        }

        response.addCookie(cookie);

        // Redirection vers le catalogue
        response.sendRedirect(
                request.getContextPath() + "/prive/livres"
        );
    }
}