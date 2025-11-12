package Servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import modelo.EditorPermisos; // <<-- CORREGIDO
import modelo.Usuario;

@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {
        
        String user = request.getParameter("username");
        String pass = request.getParameter("password");
        
        // Llama a la clase renombrada
        Usuario usuario = EditorPermisos.verificarCredenciales(user, pass); 
        
        if (usuario != null) {
            // Éxito: Se crea la sesión y se guarda el objeto Usuario
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogueado", usuario);
            
            // Redirigimos al inventario
            response.sendRedirect("inventario.jsp"); 
        } else {
            // Fallo: Se mantiene en el index con error
            request.setAttribute("errorLogin", "Usuario o contraseña incorrectos.");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }
}