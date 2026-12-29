package eva.dev.servlet;

import eva.dev.dao.LivreDAO;
import eva.dev.model.Livre;
import eva.dev.model.Lecteur;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@WebServlet("/prive/panier")
public class PanierServlet extends HttpServlet {

    private final LivreDAO livreDAO = new LivreDAO();

    // Récupérer ou créer le panier
    @SuppressWarnings("unchecked")
    private Set<Integer> getPanier(HttpSession session) {

        Set<Integer> panier =
                (Set<Integer>) session.getAttribute("panier");

        if (panier == null) {

            panier = new LinkedHashSet<>();

            session.setAttribute("panier", panier);
        }

        return panier;
    }

    // Afficher le panier
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        List<Livre> livresPanier = new ArrayList<>();

        synchronized (session) {

            Set<Integer> panier = getPanier(session);

            for (int id : panier) {

                Livre livre = livreDAO.trouverParId(id);

                if (livre != null) {
                    livresPanier.add(livre);
                }
            }

            // Récupération des messages
            request.setAttribute("succes",
                    session.getAttribute("succesPanier"));

            request.setAttribute("erreur",
                    session.getAttribute("erreurPanier"));

            // Suppression des messages après récupération
            session.removeAttribute("succesPanier");
            session.removeAttribute("erreurPanier");
        }

        request.setAttribute("livresPanier", livresPanier);

        request.getRequestDispatcher(
                "/WEB-INF/vues/panier.jsp"
        ).forward(request, response);
    }

    // Gérer les actions du panier
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession();
        Lecteur lecteur = (Lecteur) session.getAttribute("lecteur");

        String action = request.getParameter("action");

        synchronized (session) {

            Set<Integer> panier = getPanier(session);

            session.removeAttribute("succesPanier");
            session.removeAttribute("erreurPanier");

            try {

                if ("ajouter".equals(action)) {

                    int id = Integer.parseInt(
                            request.getParameter("id"));

                    Livre livre = livreDAO.trouverParId(id);

                    if (livre == null || !livre.isDisponible()) {

                        session.setAttribute("erreurPanier",
                                "Ce livre n'est pas disponible.");

                    } else if (!panier.add(id)) {

                        session.setAttribute("erreurPanier",
                                "Ce livre est déjà dans votre panier.");

                    } else {

                        session.setAttribute("succesPanier",
                                "Livre ajouté au panier.");
                    }

                } else if ("retirer".equals(action)) {

                    int id = Integer.parseInt(
                            request.getParameter("id"));

                    if (panier.remove(id)) {

                        session.setAttribute("succesPanier",
                                "Livre retiré du panier.");

                    } else {

                        session.setAttribute("erreurPanier",
                                "Ce livre n'est pas dans le panier.");
                    }

                } else if ("valider".equals(action)) {

                    if (panier.isEmpty()) {

                        session.setAttribute("erreurPanier",
                                "Votre panier est vide.");

                    } else if (livreDAO.emprunter(
                            new ArrayList<>(panier), lecteur.getEmail())) {

                        panier.clear();

                        session.setAttribute("succesPanier",
                                "Emprunt validé avec succès !");

                    } else {

                        session.setAttribute("erreurPanier",
                                "Un ou plusieurs livres ne sont plus disponibles.");
                    }

                } else {

                    session.setAttribute("erreurPanier",
                            "Action invalide.");
                }

            } catch (NumberFormatException e) {

                session.setAttribute("erreurPanier",
                        "Identifiant du livre invalide.");
            }
        }

        // Post/Redirect/Get
        response.sendRedirect(
                request.getContextPath() + "/prive/panier"
        );
    }
}