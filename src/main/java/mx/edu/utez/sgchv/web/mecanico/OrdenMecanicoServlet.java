package mx.edu.utez.sgchv.web.mecanico;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mx.edu.utez.sgchv.modelo.OrdenTrabajo;
import mx.edu.utez.sgchv.modelo.Usuario;
import mx.edu.utez.sgchv.servicio.Taller;
import mx.edu.utez.sgchv.servicio.Validaciones;

import java.io.IOException;

@WebServlet("/mecanico/orden")
public class OrdenMecanicoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        OrdenTrabajo orden = Taller.buscarOrdenPorFolio(request.getParameter("folio"));
        if (orden == null) {
            response.sendError(404, "No existe una orden con ese folio.");
            return;
        }
        mostrarOrden(request, response, orden);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        OrdenTrabajo orden = Taller.buscarOrdenPorFolio(request.getParameter("folio"));
        if (orden == null) {
            response.sendError(404, "No existe una orden con ese folio.");
            return;
        }
        Usuario mecanico = (Usuario) request.getSession().getAttribute("usuario");
        String trabajo = Validaciones.limpiar(request.getParameter("trabajoRealizado"));

        String error = null;
        if (orden.isTerminada()) {
            error = "La orden " + orden.getFolio() + " ya estaba terminada.";
        } else if (!orden.isEnProceso() || !mecanico.getUsuario().equals(orden.getUsuarioMecanico())) {
            error = "Solo el mecánico que tomó la orden " + orden.getFolio() + " puede terminarla.";
        } else {
            error = Validaciones.validarTrabajo(trabajo);
        }
        if (error == null && !Taller.terminarOrden(orden, trabajo, Taller.fechaYHora())) {
            error = "La orden " + orden.getFolio() + " ya estaba terminada.";
        }
        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("trabajoEscrito", trabajo);
            mostrarOrden(request, response, orden);
            return;
        }
        request.getSession().setAttribute("aviso", "Orden " + orden.getFolio()
                + " terminada. El trabajo quedó guardado en el historial del vehículo "
                + orden.getVehiculo().getPlacas() + ".");
        request.getSession().setAttribute("avisoTipo", "exito");
        response.sendRedirect(request.getContextPath() + "/mecanico/inicio");
    }

    private void mostrarOrden(HttpServletRequest request, HttpServletResponse response, OrdenTrabajo orden)
            throws ServletException, IOException {
        Usuario mecanico = (Usuario) request.getSession().getAttribute("usuario");
        boolean esSuya = orden.isEnProceso() && mecanico.getUsuario().equals(orden.getUsuarioMecanico());
        request.setAttribute("orden", orden);
        request.setAttribute("historial", Taller.historialAnterior(orden));
        request.setAttribute("esSuya", esSuya);
        request.getRequestDispatcher("/WEB-INF/vistas/mecanico/orden.jsp").forward(request, response);
    }
}
