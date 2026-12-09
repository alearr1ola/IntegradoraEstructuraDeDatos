package mx.edu.utez.sgchv.web.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mx.edu.utez.sgchv.modelo.Cliente;
import mx.edu.utez.sgchv.modelo.Vehiculo;
import mx.edu.utez.sgchv.servicio.Taller;
import mx.edu.utez.sgchv.servicio.Validaciones;

import java.io.IOException;
import java.time.Year;

@WebServlet("/admin/vehiculos/nuevo")
public class NuevoVehiculoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Cliente cliente = Taller.buscarClientePorId(request.getParameter("cliente"));
        if (cliente == null) {
            response.sendError(404, "No existe ese cliente.");
            return;
        }
        mostrarFormulario(request, response, cliente);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Cliente cliente = Taller.buscarClientePorId(request.getParameter("cliente"));
        if (cliente == null) {
            response.sendError(404, "No existe ese cliente.");
            return;
        }
        String marca = Validaciones.limpiar(request.getParameter("marca"));
        String modelo = Validaciones.limpiar(request.getParameter("modelo"));
        int anio = Validaciones.entero(request.getParameter("anio"), -1);
        String transmision = Validaciones.limpiar(request.getParameter("transmision"));
        String vin = Validaciones.limpiar(request.getParameter("vin")).toUpperCase();
        String placas = Validaciones.limpiar(request.getParameter("placas")).toUpperCase().replace(" ", "");
        String color = Validaciones.limpiar(request.getParameter("color"));
        String tipoMotor = Validaciones.limpiar(request.getParameter("tipoMotor"));

        String error = Validaciones.validarVehiculo(marca, modelo, anio, transmision, vin, placas, color, tipoMotor);
        if (error == null && Taller.buscarVehiculoPorPlacas(placas) != null) {
            error = "Ya existe un vehículo registrado con las placas " + placas + ".";
        } else if (error == null && Taller.buscarVehiculoPorVin(vin) != null) {
            error = "Ya existe un vehículo registrado con el VIN " + vin + ".";
        }

        Vehiculo vehiculo = null;
        if (error == null) {
            vehiculo = Taller.registrarVehiculo(cliente, marca, modelo, anio, transmision, vin, placas,
                    color, tipoMotor);
            if (vehiculo == null) {
                error = "Ya existe un vehículo registrado con esas placas o ese VIN.";
            }
        }
        if (error != null) {
            request.setAttribute("error", error);
            mostrarFormulario(request, response, cliente);
            return;
        }

        request.getSession().setAttribute("aviso", "Se agregó el " + vehiculo.getDescripcion() + " ("
                + vehiculo.getPlacas() + ") al garaje virtual de " + cliente.getNombreCompleto() + ".");
        request.getSession().setAttribute("avisoTipo", "exito");
        response.sendRedirect(request.getContextPath() + "/admin/clientes/ver?id=" + cliente.getId());
    }

    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response, Cliente cliente)
            throws ServletException, IOException {
        request.setAttribute("cliente", cliente);
        request.setAttribute("anioMaximo", Year.now().getValue() + 1);
        request.getRequestDispatcher("/WEB-INF/vistas/admin/vehiculo-form.jsp").forward(request, response);
    }
}
