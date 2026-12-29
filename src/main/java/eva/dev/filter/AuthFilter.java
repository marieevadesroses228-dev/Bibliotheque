package eva.dev.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/prive/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        HttpServletResponse res = (HttpServletResponse) response;

        // Récupération de la session
        HttpSession session = req.getSession(false);

        // Vérification de l'authentification
        if (session == null ||
                session.getAttribute("lecteur") == null) {

            res.sendRedirect(
                    req.getContextPath() + "/connexion.jsp"
            );

            return;
        }

        // Empêcher la mise en cache des pages privées
        res.setHeader("Cache-Control", "no-store");

        // Autorisation d'accès
        chain.doFilter(request, response);
    }
}