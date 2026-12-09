package mx.edu.utez.sgchv.web.mecanico;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mx.edu.utez.sgchv.modelo.Usuario;
import mx.edu.utez.sgchv.servicio.Taller;

import java.io.IOException;

@WebServlet("/mecanico/inicio")
public class PanelMecanicoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Usuario mecanico = (Usuario) request.getSession().getAttribute("usuario");
        request.setAttribute("ordenActual", Taller.ordenEnProcesoDe(mecanico.getUsuario()));
        request.setAttribute("siguiente", Taller.colaPendientes.verFrente());
        request.setAttribute("cola", Taller.colaPendientes.aArreglo());
        request.setAttribute("terminadas", Taller.ordenesTerminadas(mecanico.getUsuario()));
        request.getRequestDispatcher("/WEB-INF/vistas/mecanico/inicio.jsp").forward(request, response);
    }
}
