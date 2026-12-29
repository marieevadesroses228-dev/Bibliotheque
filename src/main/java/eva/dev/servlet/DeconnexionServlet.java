package eva.dev.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/deconnexion")
public class DeconnexionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        // Récupération de la session existante
        HttpSession session = request.getSession(false);

        // Destruction de la session
        if (session != null) {
            session.invalidate();
        }

        // Redirection vers la connexion
        response.sendRedirect(
                request.getContextPath() + "/connexion.jsp"
        );
    }
}