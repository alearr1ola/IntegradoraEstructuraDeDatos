package mx.edu.utez.sgchv.datos;

import mx.edu.utez.sgchv.estructuras.ListaEnlazada;
import mx.edu.utez.sgchv.modelo.Vehiculo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VehiculoDAO {
    public static ListaEnlazada<Vehiculo> listar() throws SQLException {
        ListaEnlazada<Vehiculo> lista = new ListaEnlazada<>();
        String sql = "SELECT placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente "
                + "FROM vehiculos ORDER BY numero";
        try (PreparedStatement consulta = Conexion.obtener().prepareStatement(sql);
             ResultSet filas = consulta.executeQuery()) {
            while (filas.next()) {
                lista.agregar(new Vehiculo(filas.getString("placas"), filas.getString("vin"),
                        filas.getString("marca"), filas.getString("modelo"), filas.getInt("anio"),
                        filas.getString("transmision"), filas.getString("color"), filas.getString("tipo_motor"),
                        filas.getString("id_cliente")));
            }
        }
        return lista;
    }

    public static void insertar(Vehiculo vehiculo) throws SQLException {
        String sql = "INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, "
                + "id_cliente) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement sentencia = Conexion.obtener().prepareStatement(sql)) {
            sentencia.setString(1, vehiculo.getPlacas());
            sentencia.setString(2, vehiculo.getVin());
            sentencia.setString(3, vehiculo.getMarca());
            sentencia.setString(4, vehiculo.getModelo());
            sentencia.setInt(5, vehiculo.getAnio());
            sentencia.setString(6, vehiculo.getTransmision());
            sentencia.setString(7, vehiculo.getColor());
            sentencia.setString(8, vehiculo.getTipoMotor());
            sentencia.setString(9, vehiculo.getIdCliente());
            sentencia.executeUpdate();
        }
    }
}
