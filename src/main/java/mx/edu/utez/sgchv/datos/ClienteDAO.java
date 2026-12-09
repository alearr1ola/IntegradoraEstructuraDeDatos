package mx.edu.utez.sgchv.datos;

import mx.edu.utez.sgchv.estructuras.ListaEnlazada;
import mx.edu.utez.sgchv.modelo.Cliente;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDAO {
    public static ListaEnlazada<Cliente> listar() throws SQLException {
        ListaEnlazada<Cliente> lista = new ListaEnlazada<>();
        String sql = "SELECT id, nombre_completo, direccion, codigo_postal, telefono_celular, telefono_emergencia, "
                + "fecha_registro FROM clientes ORDER BY TO_NUMBER(SUBSTR(id, 5))";
        try (PreparedStatement consulta = Conexion.obtener().prepareStatement(sql);
             ResultSet filas = consulta.executeQuery()) {
            while (filas.next()) {
                lista.agregar(new Cliente(filas.getString("id"), filas.getString("nombre_completo"),
                        filas.getString("direccion"), filas.getString("codigo_postal"),
                        filas.getString("telefono_celular"), filas.getString("telefono_emergencia"),
                        filas.getString("fecha_registro")));
            }
        }
        return lista;
    }

    public static void insertar(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO clientes (id, nombre_completo, direccion, codigo_postal, telefono_celular, "
                + "telefono_emergencia, fecha_registro) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement sentencia = Conexion.obtener().prepareStatement(sql)) {
            sentencia.setString(1, cliente.getId());
            sentencia.setString(2, cliente.getNombreCompleto());
            sentencia.setString(3, cliente.getDireccion());
            sentencia.setString(4, cliente.getCodigoPostal());
            sentencia.setString(5, cliente.getTelefonoCelular());
            sentencia.setString(6, cliente.getTelefonoEmergencia());
            sentencia.setString(7, cliente.getFechaRegistro());
            sentencia.executeUpdate();
        }
    }

    public static void actualizar(String id, String nombre, String direccion, String codigoPostal,
                                  String celular, String emergencia) throws SQLException {
        String sql = "UPDATE clientes SET nombre_completo = ?, direccion = ?, codigo_postal = ?, "
                + "telefono_celular = ?, telefono_emergencia = ? WHERE id = ?";
        try (PreparedStatement sentencia = Conexion.obtener().prepareStatement(sql)) {
            sentencia.setString(1, nombre);
            sentencia.setString(2, direccion);
            sentencia.setString(3, codigoPostal);
            sentencia.setString(4, celular);
            sentencia.setString(5, emergencia);
            sentencia.setString(6, id);
            sentencia.executeUpdate();
        }
    }
}
