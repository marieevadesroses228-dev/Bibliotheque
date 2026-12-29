package eva.dev.servlet;

import eva.dev.dao.EmpruntDAO;
import eva.dev.model.Lecteur;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/prive/emprunts")
public class EmpruntServlet extends HttpServlet {

    private final EmpruntDAO empruntDAO = new EmpruntDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Récupération du lecteur connecté
        Lecteur lecteur = (Lecteur) request.getSession()
                .getAttribute("lecteur");

        // Récupération de ses emprunts
        request.setAttribute("emprunts",
                empruntDAO.trouverParEmail(lecteur.getEmail()));

        // Transmission à la vue
        request.getRequestDispatcher(
                "/WEB-INF/vues/emprunts.jsp"
        ).forward(request, response);
    }
}