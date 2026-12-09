package mx.edu.utez.sgchv.datos;

import mx.edu.utez.sgchv.estructuras.ListaEnlazada;
import mx.edu.utez.sgchv.modelo.HojaIngreso;
import mx.edu.utez.sgchv.modelo.OrdenTrabajo;
import mx.edu.utez.sgchv.modelo.Vehiculo;
import mx.edu.utez.sgchv.servicio.Taller;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrdenDAO {
    public static ListaEnlazada<OrdenTrabajo> listar() throws SQLException {
        ListaEnlazada<OrdenTrabajo> lista = new ListaEnlazada<>();
        String sql = "SELECT * FROM ordenes ORDER BY TO_NUMBER(SUBSTR(folio, 4))";
        try (PreparedStatement consulta = Conexion.obtener().prepareStatement(sql);
             ResultSet filas = consulta.executeQuery()) {
            while (filas.next()) {
                Vehiculo vehiculo = Taller.buscarVehiculoPorPlacas(filas.getString("placas"));
                HojaIngreso hoja = new HojaIngreso(filas.getInt("kilometraje"), filas.getInt("nivel_combustible"),
                        aBooleanos(filas.getString("sistemas")), aBooleanos(filas.getString("testigos")),
                        aEnteros(filas.getString("danos")), aEnteros(filas.getString("neumaticos")),
                        sinNulo(filas.getString("observaciones")), filas.getString("fecha_ingreso"),
                        filas.getString("registrado_por"));
                OrdenTrabajo orden = new OrdenTrabajo(filas.getString("folio"), vehiculo,
                        filas.getString("falla_reportada"), hoja);

                String estado = filas.getString("estado");
                if (!estado.equals("En cola")) {
                    orden.iniciar(filas.getString("usuario_mecanico"), filas.getString("nombre_mecanico"),
                            filas.getString("fecha_inicio"));
                }
                if (estado.equals("Terminada")) {
                    orden.terminar(filas.getString("trabajo_realizado"), filas.getString("fecha_termino"));
                }
                lista.agregar(orden);
            }
        }
        return lista;
    }

    public static void insertar(OrdenTrabajo orden) throws SQLException {
        HojaIngreso hoja = orden.getHojaIngreso();
        String sql = "INSERT INTO ordenes (folio, placas, falla_reportada, estado, kilometraje, nivel_combustible, "
                + "sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement sentencia = Conexion.obtener().prepareStatement(sql)) {
            sentencia.setString(1, orden.getFolio());
            sentencia.setString(2, orden.getVehiculo().getPlacas());
            sentencia.setString(3, orden.getFallaReportada());
            sentencia.setString(4, orden.getEstado());
            sentencia.setInt(5, hoja.getKilometraje());
            sentencia.setInt(6, hoja.getNivelCombustible());
            sentencia.setString(7, aTexto(hoja.getSistemasFuncionan()));
            sentencia.setString(8, aTexto(hoja.getTestigosEncendidos()));
            sentencia.setString(9, aTexto(hoja.getDanosCarroceria()));
            sentencia.setString(10, aTexto(hoja.getEstadoNeumaticos()));
            sentencia.setString(11, hoja.getObservaciones());
            sentencia.setString(12, hoja.getFechaIngreso());
            sentencia.setString(13, hoja.getRegistradoPor());
            sentencia.executeUpdate();
        }
    }

    public static void iniciar(String folio, String usuarioMecanico, String nombreMecanico, String fecha)
            throws SQLException {
        String sql = "UPDATE ordenes SET estado = 'En proceso', usuario_mecanico = ?, nombre_mecanico = ?, "
                + "fecha_inicio = ? WHERE folio = ?";
        try (PreparedStatement sentencia = Conexion.obtener().prepareStatement(sql)) {
            sentencia.setString(1, usuarioMecanico);
            sentencia.setString(2, nombreMecanico);
            sentencia.setString(3, fecha);
            sentencia.setString(4, folio);
            sentencia.executeUpdate();
        }
    }

    public static void terminar(String folio, String trabajoRealizado, String fecha) throws SQLException {
        String sql = "UPDATE ordenes SET estado = 'Terminada', trabajo_realizado = ?, fecha_termino = ? "
                + "WHERE folio = ?";
        try (PreparedStatement sentencia = Conexion.obtener().prepareStatement(sql)) {
            sentencia.setString(1, trabajoRealizado);
            sentencia.setString(2, fecha);
            sentencia.setString(3, folio);
            sentencia.executeUpdate();
        }
    }

    private static String aTexto(boolean[] arreglo) {
        String texto = "";
        for (int i = 0; i < arreglo.length; i++) {
            texto = texto + (arreglo[i] ? "1" : "0");
        }
        return texto;
    }

    private static String aTexto(int[] arreglo) {
        String texto = "";
        for (int i = 0; i < arreglo.length; i++) {
            texto = texto + arreglo[i];
        }
        return texto;
    }

    private static boolean[] aBooleanos(String texto) {
        boolean[] arreglo = new boolean[texto.length()];
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = texto.charAt(i) == '1';
        }
        return arreglo;
    }

    private static int[] aEnteros(String texto) {
        int[] arreglo = new int[texto.length()];
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = texto.charAt(i) - '0';
        }
        return arreglo;
    }

    private static String sinNulo(String texto) {
        return texto == null ? "" : texto;
    }
}
