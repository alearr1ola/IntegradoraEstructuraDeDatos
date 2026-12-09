package mx.edu.utez.sgchv.web.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mx.edu.utez.sgchv.modelo.Cliente;
import mx.edu.utez.sgchv.servicio.Taller;
import mx.edu.utez.sgchv.servicio.Validaciones;

import java.io.IOException;

@WebServlet({"/admin/clientes/nuevo", "/admin/clientes/editar"})
public class ClienteFormServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        boolean esEdicion = request.getServletPath().endsWith("/editar");
        Cliente cliente = esEdicion ? Taller.buscarClientePorId(request.getParameter("id")) : null;
        if (esEdicion && cliente == null) {
            response.sendError(404, "No existe ese cliente.");
            return;
        }
        mostrarFormulario(request, response, cliente, esEdicion, null);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        boolean esEdicion = request.getServletPath().endsWith("/editar");
        Cliente cliente = esEdicion ? Taller.buscarClientePorId(request.getParameter("id")) : null;
        if (esEdicion && cliente == null) {
            response.sendError(404, "No existe ese cliente.");
            return;
        }
        String nombre = Validaciones.limpiar(request.getParameter("nombreCompleto"));
        String direccion = Validaciones.limpiar(request.getParameter("direccion"));
        String codigoPostal = Validaciones.limpiar(request.getParameter("codigoPostal"));
        String celular = Validaciones.limpiar(request.getParameter("telefonoCelular"));
        String emergencia = Validaciones.limpiar(request.getParameter("telefonoEmergencia"));

        String error = Validaciones.validarCliente(nombre, direccion, codigoPostal, celular, emergencia);
        if (error != null) {
            String id = esEdicion ? cliente.getId() : "";
            Cliente escrito = new Cliente(id, nombre, direccion, codigoPostal, celular, emergencia, "");
            mostrarFormulario(request, response, escrito, esEdicion, error);
            return;
        }

        String aviso;
        if (esEdicion) {
            Taller.actualizarCliente(cliente, nombre, direccion, codigoPostal, celular, emergencia);
            aviso = "Se actualizaron los datos del cliente " + cliente.getId() + ".";
        } else {
            cliente = Taller.registrarCliente(nombre, direccion, codigoPostal, celular, emergencia, Taller.fechaDeHoy());
            aviso = "Cliente registrado con el ID " + cliente.getId() + ". Ahora agrega sus vehículos a su garaje virtual.";
        }

        request.getSession().setAttribute("aviso", aviso);
        request.getSession().setAttribute("avisoTipo", "exito");
        response.sendRedirect(request.getContextPath() + "/admin/clientes/ver?id=" + cliente.getId());
    }

    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response, Cliente cliente,
                                   boolean esEdicion, String error) throws ServletException, IOException {
        request.setAttribute("cliente", cliente);
        request.setAttribute("esEdicion", esEdicion);
        request.setAttribute("error", error);
        request.getRequestDispatcher("/WEB-INF/vistas/admin/cliente-form.jsp").forward(request, response);
    }
}
