package mx.edu.utez.sgchv.web.admin;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mx.edu.utez.sgchv.modelo.Cliente;
import mx.edu.utez.sgchv.modelo.OrdenTrabajo;
import mx.edu.utez.sgchv.modelo.Vehiculo;
import mx.edu.utez.sgchv.servicio.Taller;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/admin/buscar")
public class    BuscarServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String texto = request.getParameter("q");
        String inicio = request.getContextPath();
        if (texto == null || texto.trim().isEmpty()) {
            response.sendRedirect(inicio + "/admin/clientes");
            return;
        }
        texto = texto.trim();
        if (texto.length() > 60) {
            texto = texto.substring(0, 60);
        }

        if (texto.toUpperCase().startsWith("OT")) {
            OrdenTrabajo orden = Taller.buscarOrdenPorFolio(texto);
            if (orden != null) {
                response.sendRedirect(inicio + "/admin/ordenes/ver?folio=" + orden.getFolio());
                return;
            }
        }

        Cliente cliente = Taller.buscarClientePorId(texto);
        if (cliente != null) {
            response.sendRedirect(inicio + "/admin/clientes/ver?id=" + cliente.getId());
            return;
        }

        Vehiculo vehiculo = Taller.buscarVehiculoPorPlacas(texto);
        if (vehiculo != null) {
            response.sendRedirect(inicio + "/admin/vehiculos/ver?placas=" + vehiculo.getPlacas());
            return;
        }

        response.sendRedirect(inicio + "/admin/clientes?q=" + URLEncoder.encode(texto, StandardCharsets.UTF_8));
    }
}
