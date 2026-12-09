package mx.edu.utez.sgchv.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mx.edu.utez.sgchv.modelo.Usuario;
import mx.edu.utez.sgchv.servicio.Taller;
import mx.edu.utez.sgchv.servicio.Validaciones;

import java.io.IOException;

@WebServlet(urlPatterns = {"", "/login"})
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");
        if (usuario != null) {
            irAInicio(usuario, request, response);
            return;
        }
        mostrarFormulario(request, response, null, "");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nombreUsuario = Validaciones.limpiar(request.getParameter("usuario"));
        String contrasena = request.getParameter("contrasena");
        if (contrasena == null) {
            contrasena = "";
        }

        if (nombreUsuario.isEmpty() || contrasena.isEmpty()) {
            mostrarFormulario(request, response, "Escribe tu usuario y tu contraseña.", nombreUsuario);
            return;
        }
        if (!Validaciones.usuarioValido(nombreUsuario) || contrasena.length() > 50) {
            mostrarFormulario(request, response, "Usuario o contraseña incorrectos.", nombreUsuario);
            return;
        }

        Usuario usuario = Taller.autenticar(nombreUsuario, contrasena);
        if (usuario == null) {
            mostrarFormulario(request, response, "Usuario o contraseña incorrectos.", nombreUsuario);
            return;
        }
        request.getSession().setAttribute("usuario", usuario);
        irAInicio(usuario, request, response);
    }

    private void irAInicio(Usuario usuario, HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        if (usuario.isAdministrador()) {
            response.sendRedirect(request.getContextPath() + "/admin/inicio");
        } else {
            response.sendRedirect(request.getContextPath() + "/mecanico/inicio");
        }
    }

    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response, String error,
                                   String usuarioEscrito) throws ServletException, IOException {
        request.setAttribute("error", error);
        request.setAttribute("usuarioEscrito", usuarioEscrito);
        request.setAttribute("usuariosDemo", Taller.usuarios);
        request.getRequestDispatcher("/WEB-INF/vistas/login.jsp").forward(request, response);
    }
}
