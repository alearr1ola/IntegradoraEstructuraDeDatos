package mx.edu.utez.sgchv.web.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mx.edu.utez.sgchv.servicio.Taller;

import java.io.IOException;

@WebServlet("/admin/ordenes")
public class OrdenesServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("cola", Taller.colaPendientes.aArreglo());
        request.setAttribute("enProceso", Taller.ordenesEnProceso());
        request.setAttribute("terminadas", Taller.ordenesTerminadas(null));
        request.getRequestDispatcher("/WEB-INF/vistas/admin/ordenes.jsp").forward(request, response);
    }
}
