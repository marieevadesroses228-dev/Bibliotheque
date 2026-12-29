package eva.dev.servlet;

import eva.dev.dao.LivreDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/prive/livres")
public class LivreServlet extends HttpServlet {

    private final LivreDAO livreDAO = new LivreDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Récupération du catalogue
        request.setAttribute("livres", livreDAO.trouverTous());

        // Transmission des données à la vue
        request.getRequestDispatcher(
                "/WEB-INF/vues/catalogue.jsp"
        ).forward(request, response);
    }
}