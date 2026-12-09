package mx.edu.utez.sgchv.web.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mx.edu.utez.sgchv.modelo.Catalogos;
import mx.edu.utez.sgchv.modelo.HojaIngreso;
import mx.edu.utez.sgchv.modelo.OrdenTrabajo;
import mx.edu.utez.sgchv.modelo.Usuario;
import mx.edu.utez.sgchv.modelo.Vehiculo;
import mx.edu.utez.sgchv.servicio.Taller;
import mx.edu.utez.sgchv.servicio.Validaciones;

import java.io.IOException;

@WebServlet("/admin/checkin")
public class CheckInServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Vehiculo vehiculo = Taller.buscarVehiculoPorPlacas(request.getParameter("placas"));
        if (vehiculo == null) {
            response.sendError(404, "No existe un vehículo con esas placas.");
            return;
        }
        if (vehiculo.isEnTaller()) {
            request.getSession().setAttribute("aviso", "El vehículo " + vehiculo.getPlacas()
                    + " ya está en el taller con la orden " + vehiculo.getUltimaOrden().getFolio()
                    + ". Debe terminarse antes de registrar otro ingreso.");
            request.getSession().setAttribute("avisoTipo", "error");
            response.sendRedirect(request.getContextPath() + "/admin/vehiculos/ver?placas=" + vehiculo.getPlacas());
            return;
        }
        mostrarFormulario(request, response, vehiculo, HojaIngreso.enBlanco());
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Vehiculo vehiculo = Taller.buscarVehiculoPorPlacas(request.getParameter("placas"));
        if (vehiculo == null) {
            response.sendError(404, "No existe un vehículo con esas placas.");
            return;
        }

        boolean[] sistemas = new boolean[Catalogos.SISTEMAS.length];
        boolean sistemasCompletos = true;
        for (int i = 0; i < sistemas.length; i++) {
            String respuesta = request.getParameter("sistema_" + i);
            if (!"si".equals(respuesta) && !"no".equals(respuesta)) {
                sistemasCompletos = false;
            }
            sistemas[i] = "si".equals(respuesta);
        }
        boolean[] testigos = new boolean[Catalogos.TESTIGOS.length];
        for (int i = 0; i < testigos.length; i++) {
            testigos[i] = request.getParameter("testigo_" + i) != null;
        }
        int[] danos = new int[Catalogos.ZONAS_CARROCERIA.length];
        for (int i = 0; i < danos.length; i++) {
            danos[i] = Validaciones.entero(request.getParameter("dano_" + i), -1);
        }
        int[] neumaticos = new int[Catalogos.NEUMATICOS.length];
        for (int i = 0; i < neumaticos.length; i++) {
            neumaticos[i] = Validaciones.entero(request.getParameter("neumatico_" + i), -1);
        }
        int kilometraje = Validaciones.entero(request.getParameter("kilometraje"), -1);
        int combustible = Validaciones.entero(request.getParameter("combustible"), -1);
        String observaciones = Validaciones.limpiar(request.getParameter("observaciones"));
        String falla = Validaciones.limpiar(request.getParameter("fallaReportada"));
        Usuario recepcionista = (Usuario) request.getSession().getAttribute("usuario");

        HojaIngreso hoja = new HojaIngreso(kilometraje, combustible, sistemas, testigos, danos, neumaticos,
                observaciones, Taller.fechaYHora(), recepcionista.getNombre());

        int kilometrajeAnterior = -1;
        if (vehiculo.getUltimaOrden() != null) {
            kilometrajeAnterior = vehiculo.getUltimaOrden().getHojaIngreso().getKilometraje();
        }

        String error = null;
        if (vehiculo.isEnTaller()) {
            error = "Este vehículo ya está en el taller con la orden " + vehiculo.getUltimaOrden().getFolio() + ".";
        } else if (!sistemasCompletos) {
            error = "Indica si funciona o no cada uno de los sistemas.";
        } else if (!Validaciones.posicionesValidas(danos, Catalogos.TIPOS_DANO.length)) {
            error = "Hay un tipo de daño no válido en la carrocería.";
        } else if (!Validaciones.posicionesValidas(neumaticos, Catalogos.ESTADOS_NEUMATICO.length)) {
            error = "Selecciona el estado de cada neumático.";
        } else {
            error = Validaciones.validarIngreso(kilometraje, kilometrajeAnterior, combustible, falla, observaciones);
        }

        OrdenTrabajo orden = null;
        if (error == null) {
            orden = Taller.registrarIngreso(vehiculo, falla, hoja);
            if (orden == null) {
                error = "Este vehículo ya está en el taller con la orden " + vehiculo.getUltimaOrden().getFolio() + ".";
            }
        }
        if (error != null) {
            request.setAttribute("error", error);
            mostrarFormulario(request, response, vehiculo, hoja);
            return;
        }
        request.getSession().setAttribute("aviso", "Ingreso registrado. Se creó la orden " + orden.getFolio()
                + " y quedó en la posición " + Taller.posicionEnCola(orden) + " de la cola de espera.");
        request.getSession().setAttribute("avisoTipo", "exito");
        response.sendRedirect(request.getContextPath() + "/admin/ordenes/ver?folio=" + orden.getFolio());
    }

    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response, Vehiculo vehiculo,
                                   HojaIngreso hoja) throws ServletException, IOException {
        request.setAttribute("vehiculo", vehiculo);
        request.setAttribute("dueno", Taller.buscarClientePorId(vehiculo.getIdCliente()));
        request.setAttribute("ultima", vehiculo.getUltimaOrden());
        request.setAttribute("hoja", hoja);
        request.getRequestDispatcher("/WEB-INF/vistas/admin/checkin.jsp").forward(request, response);
    }
}
