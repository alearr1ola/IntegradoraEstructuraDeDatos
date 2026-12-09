package mx.edu.utez.sgchv.servicio;

import mx.edu.utez.sgchv.estructuras.Cola;
import mx.edu.utez.sgchv.estructuras.ListaEnlazada;
import mx.edu.utez.sgchv.estructuras.Nodo;
import mx.edu.utez.sgchv.estructuras.Pila;
import mx.edu.utez.sgchv.modelo.Cliente;
import mx.edu.utez.sgchv.modelo.HojaIngreso;
import mx.edu.utez.sgchv.modelo.OrdenTrabajo;
import mx.edu.utez.sgchv.modelo.Usuario;
import mx.edu.utez.sgchv.modelo.Vehiculo;

import mx.edu.utez.sgchv.datos.ClienteDAO;
import mx.edu.utez.sgchv.datos.OrdenDAO;
import mx.edu.utez.sgchv.datos.UsuarioDAO;
import mx.edu.utez.sgchv.datos.VehiculoDAO;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Taller {
    public static ListaEnlazada<Cliente> clientes = new ListaEnlazada<>();
    public static ListaEnlazada<OrdenTrabajo> ordenes = new ListaEnlazada<>();
    public static Cola<OrdenTrabajo> colaPendientes = new Cola<>();
    public static int contadorClientes = 0;
    public static int contadorOrdenes = 0;

    public static Usuario[] usuarios = {
        new Usuario("recepcion", "recepcion123", "Recepción", "Recepcionista", "ADMIN"),
        new Usuario("gerente", "gerente123", "Gerencia", "Gerente", "ADMIN"),
        new Usuario("mecanico1", "mecanico123", "Mecánico 1", "Mecánico", "MECANICO"),
        new Usuario("mecanico2", "mecanico123", "Mecánico 2", "Mecánico", "MECANICO")
    };

    public static Usuario autenticar(String usuario, String contrasena) {
        for (int i = 0; i < usuarios.length; i++) {
            if (usuarios[i].getUsuario().equals(usuario) && usuarios[i].getContrasena().equals(contrasena)) {
                return usuarios[i];
            }
        }
        return null;
    }

    public static synchronized Cliente registrarCliente(String nombre, String direccion, String codigoPostal,
                                           String celular, String emergencia, String fecha) {
        String id = "CLI-" + String.format("%04d", contadorClientes + 1);
        Cliente cliente = new Cliente(id, nombre, direccion, codigoPostal, formatoTelefono(celular),
                formatoTelefono(emergencia), fecha);
        try {
            ClienteDAO.insertar(cliente);
        } catch (SQLException e) {
            throw errorBaseDeDatos(e);
        }
        contadorClientes++;
        clientes.agregar(cliente);
        return cliente;
    }

    public static synchronized void actualizarCliente(Cliente cliente, String nombre, String direccion, String codigoPostal,
                                         String celular, String emergencia) {
        String celularConFormato = formatoTelefono(celular);
        String emergenciaConFormato = formatoTelefono(emergencia);
        try {
            ClienteDAO.actualizar(cliente.getId(), nombre, direccion, codigoPostal, celularConFormato,
                    emergenciaConFormato);
        } catch (SQLException e) {
            throw errorBaseDeDatos(e);
        }
        cliente.setNombreCompleto(nombre);
        cliente.setDireccion(direccion);
        cliente.setCodigoPostal(codigoPostal);
        cliente.setTelefonoCelular(celularConFormato);
        cliente.setTelefonoEmergencia(emergenciaConFormato);
    }

    public static Cliente buscarClientePorId(String texto) {
        String id = formatoId(texto);
        Cliente[] arreglo = aArreglo(clientes);
        return Algoritmos.busquedaBinaria(arreglo, id);
    }

    public static Cliente[] listarClientes(String filtro) {
        String buscado = Algoritmos.quitarAcentos(filtro.trim());
        ListaEnlazada<Cliente> encontrados = new ListaEnlazada<>();

        Nodo<Cliente> aux = clientes.getCabeza();
        while (aux != null) {
            Cliente cliente = aux.getDato();
            boolean coincide = Algoritmos.quitarAcentos(cliente.getNombreCompleto()).contains(buscado)
                    || cliente.getId().toLowerCase().contains(buscado)
                    || soloNumeros(cliente.getTelefonoCelular()).contains(buscado);
            if (coincide) {
                encontrados.agregar(cliente);
            }
            aux = aux.getSiguiente();
        }

        Cliente[] arreglo = aArreglo(encontrados);
        Algoritmos.mergeSort(arreglo);
        return arreglo;
    }

    public static String formatoId(String texto) {
        if (texto == null) {
            return "";
        }
        String numero = texto.toUpperCase().replace("CLI", "").replace("-", "").replace(" ", "");
        try {
            return "CLI-" + String.format("%04d", Integer.parseInt(numero));
        } catch (NumberFormatException e) {
            return "";
        }
    }

    public static Cliente[] aArreglo(ListaEnlazada<Cliente> lista) {
        Cliente[] arreglo = new Cliente[lista.tamanio()];
        Nodo<Cliente> aux = lista.getCabeza();
        int i = 0;
        while (aux != null) {
            arreglo[i] = aux.getDato();
            aux = aux.getSiguiente();
            i++;
        }
        return arreglo;
    }

    public static synchronized Vehiculo registrarVehiculo(Cliente dueno, String marca, String modelo, int anio,
                                             String transmision, String vin, String placas,
                                             String color, String tipoMotor) {
        if (buscarVehiculoPorPlacas(placas) != null || buscarVehiculoPorVin(vin) != null) {
            return null;
        }
        Vehiculo vehiculo = new Vehiculo(placas, vin, marca, modelo, anio, transmision, color, tipoMotor,
                dueno.getId());
        try {
            VehiculoDAO.insertar(vehiculo);
        } catch (SQLException e) {
            throw errorBaseDeDatos(e);
        }
        dueno.getVehiculos().agregar(vehiculo);
        return vehiculo;
    }

    public static Vehiculo buscarVehiculoPorPlacas(String placas) {
        return buscarVehiculo(limpiarPlacas(placas), true);
    }

    public static Vehiculo buscarVehiculoPorVin(String vin) {
        return buscarVehiculo(vin, false);
    }

    private static Vehiculo buscarVehiculo(String buscado, boolean porPlacas) {
        Nodo<Cliente> auxCliente = clientes.getCabeza();
        while (auxCliente != null) {
            Nodo<Vehiculo> auxVehiculo = auxCliente.getDato().getVehiculos().getCabeza();
            while (auxVehiculo != null) {
                Vehiculo vehiculo = auxVehiculo.getDato();
                String valor = porPlacas ? limpiarPlacas(vehiculo.getPlacas()) : vehiculo.getVin();
                if (valor.equals(buscado)) {
                    return vehiculo;
                }
                auxVehiculo = auxVehiculo.getSiguiente();
            }
            auxCliente = auxCliente.getSiguiente();
        }
        return null;
    }

    public static int contarVehiculos() {
        int total = 0;
        Nodo<Cliente> aux = clientes.getCabeza();
        while (aux != null) {
            total = total + aux.getDato().getCantidadVehiculos();
            aux = aux.getSiguiente();
        }
        return total;
    }

    public static String limpiarPlacas(String placas) {
        if (placas == null) {
            return "";
        }
        return placas.toUpperCase().replace("-", "").replace(" ", "");
    }

    public static synchronized OrdenTrabajo registrarIngreso(Vehiculo vehiculo, String falla, HojaIngreso hoja) {
        if (vehiculo.isEnTaller()) {
            return null;
        }
        String folio = "OT-" + String.format("%04d", contadorOrdenes + 1);
        OrdenTrabajo orden = new OrdenTrabajo(folio, vehiculo, falla, hoja);
        try {
            OrdenDAO.insertar(orden);
        } catch (SQLException e) {
            throw errorBaseDeDatos(e);
        }
        contadorOrdenes++;
        vehiculo.getHistorial().apilar(orden);
        colaPendientes.encolar(orden);
        ordenes.agregar(orden);
        return orden;
    }

    public static OrdenTrabajo buscarOrdenPorFolio(String texto) {
        String folio = formatoFolio(texto);
        Nodo<OrdenTrabajo> aux = ordenes.getCabeza();
        while (aux != null) {
            if (aux.getDato().getFolio().equals(folio)) {
                return aux.getDato();
            }
            aux = aux.getSiguiente();
        }
        return null;
    }

    public static String formatoFolio(String texto) {
        if (texto == null) {
            return "";
        }
        String numero = texto.toUpperCase().replace("OT", "").replace("-", "").replace(" ", "");
        try {
            return "OT-" + String.format("%04d", Integer.parseInt(numero));
        } catch (NumberFormatException e) {
            return "";
        }
    }

    public static int posicionEnCola(OrdenTrabajo orden) {
        int posicion = 1;
        Nodo<OrdenTrabajo> aux = colaPendientes.getFrente();
        while (aux != null) {
            if (aux.getDato() == orden) {
                return posicion;
            }
            posicion++;
            aux = aux.getSiguiente();
        }
        return -1;
    }

    public static synchronized OrdenTrabajo tomarSiguienteOrden(Usuario mecanico, String fecha) {
        OrdenTrabajo orden = colaPendientes.verFrente();
        if (orden == null) {
            return null;
        }
        try {
            OrdenDAO.iniciar(orden.getFolio(), mecanico.getUsuario(), mecanico.getNombre(), fecha);
        } catch (SQLException e) {
            throw errorBaseDeDatos(e);
        }
        colaPendientes.desencolar();
        orden.iniciar(mecanico.getUsuario(), mecanico.getNombre(), fecha);
        return orden;
    }

    public static synchronized boolean terminarOrden(OrdenTrabajo orden, String trabajoRealizado, String fecha) {
        if (!orden.isEnProceso()) {
            return false;
        }
        try {
            OrdenDAO.terminar(orden.getFolio(), trabajoRealizado, fecha);
        } catch (SQLException e) {
            throw errorBaseDeDatos(e);
        }
        orden.terminar(trabajoRealizado, fecha);
        return true;
    }

    public static OrdenTrabajo ordenEnProcesoDe(String usuarioMecanico) {
        Nodo<OrdenTrabajo> aux = ordenes.getCabeza();
        while (aux != null) {
            OrdenTrabajo orden = aux.getDato();
            if (orden.isEnProceso() && orden.getUsuarioMecanico().equals(usuarioMecanico)) {
                return orden;
            }
            aux = aux.getSiguiente();
        }
        return null;
    }

    public static Object[] ordenesEnProceso() {
        ListaEnlazada<OrdenTrabajo> enProceso = new ListaEnlazada<>();
        Nodo<OrdenTrabajo> aux = ordenes.getCabeza();
        while (aux != null) {
            if (aux.getDato().isEnProceso()) {
                enProceso.agregar(aux.getDato());
            }
            aux = aux.getSiguiente();
        }
        return enProceso.aArreglo();
    }

    public static Object[] ordenesTerminadas(String usuarioMecanico) {
        Pila<OrdenTrabajo> pila = new Pila<>();
        Nodo<OrdenTrabajo> aux = ordenes.getCabeza();
        while (aux != null) {
            OrdenTrabajo orden = aux.getDato();
            boolean esDelMecanico = usuarioMecanico == null || usuarioMecanico.equals(orden.getUsuarioMecanico());
            if (orden.isTerminada() && esDelMecanico) {
                pila.apilar(orden);
            }
            aux = aux.getSiguiente();
        }
        return pila.aArreglo();
    }

    public static Object[] ultimasOrdenes(int cantidad) {
        Pila<OrdenTrabajo> pila = new Pila<>();
        Nodo<OrdenTrabajo> aux = ordenes.getCabeza();
        while (aux != null) {
            pila.apilar(aux.getDato());
            aux = aux.getSiguiente();
        }
        if (cantidad > pila.tamanio()) {
            cantidad = pila.tamanio();
        }
        Object[] resultado = new Object[cantidad];
        for (int i = 0; i < cantidad; i++) {
            resultado[i] = pila.desapilar();
        }
        return resultado;
    }

    public static Object[] historialAnterior(OrdenTrabajo orden) {
        ListaEnlazada<OrdenTrabajo> anteriores = new ListaEnlazada<>();
        Nodo<OrdenTrabajo> aux = orden.getVehiculo().getHistorial().getTope();
        boolean yaPaso = false;
        while (aux != null) {
            if (yaPaso) {
                anteriores.agregar(aux.getDato());
            }
            if (aux.getDato() == orden) {
                yaPaso = true;
            }
            aux = aux.getSiguiente();
        }
        return anteriores.aArreglo();
    }

    public static String soloNumeros(String texto) {
        String numeros = "";
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c >= '0' && c <= '9') {
                numeros = numeros + c;
            }
        }
        return numeros;
    }

    public static String formatoTelefono(String texto) {
        String n = soloNumeros(texto);
        return n.substring(0, 3) + " " + n.substring(3, 6) + " " + n.substring(6);
    }

    public static String fechaDeHoy() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public static String fechaYHora() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    private static RuntimeException errorBaseDeDatos(SQLException e) {
        return new RuntimeException("No se pudo guardar en la base de datos: " + e.getMessage(), e);
    }

    public static synchronized boolean cargar() throws SQLException {
        Usuario[] deLaBase = UsuarioDAO.listar();
        if (deLaBase.length == 0) {
            for (int i = 0; i < usuarios.length; i++) {
                UsuarioDAO.insertar(usuarios[i]);
            }
        } else {
            usuarios = deLaBase;
        }

        clientes = ClienteDAO.listar();
        ordenes = new ListaEnlazada<>();
        colaPendientes = new Cola<>();
        contadorClientes = 0;
        contadorOrdenes = 0;
        if (clientes.estaVacia()) {
            return false;
        }
        Cliente[] arreglo = aArreglo(clientes);
        contadorClientes = Integer.parseInt(arreglo[arreglo.length - 1].getId().substring(4));

        Nodo<Vehiculo> auxVehiculo = VehiculoDAO.listar().getCabeza();
        while (auxVehiculo != null) {
            Vehiculo vehiculo = auxVehiculo.getDato();
            buscarClientePorId(vehiculo.getIdCliente()).getVehiculos().agregar(vehiculo);
            auxVehiculo = auxVehiculo.getSiguiente();
        }

        Nodo<OrdenTrabajo> auxOrden = OrdenDAO.listar().getCabeza();
        while (auxOrden != null) {
            OrdenTrabajo orden = auxOrden.getDato();
            ordenes.agregar(orden);
            orden.getVehiculo().getHistorial().apilar(orden);
            if (orden.isPendiente()) {
                colaPendientes.encolar(orden);
            }
            contadorOrdenes = Integer.parseInt(orden.getFolio().substring(3));
            auxOrden = auxOrden.getSiguiente();
        }
        return true;
    }
}
