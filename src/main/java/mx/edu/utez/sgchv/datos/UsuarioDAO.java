package mx.edu.utez.sgchv.datos;

import mx.edu.utez.sgchv.estructuras.ListaEnlazada;
import mx.edu.utez.sgchv.estructuras.Nodo;
import mx.edu.utez.sgchv.modelo.Usuario;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {
    public static Usuario[] listar() throws SQLException {
        ListaEnlazada<Usuario> lista = new ListaEnlazada<>();
        String sql = "SELECT usuario, contrasena, nombre, puesto, rol FROM usuarios ORDER BY rol, usuario";
        try (PreparedStatement consulta = Conexion.obtener().prepareStatement(sql);
             ResultSet filas = consulta.executeQuery()) {
            while (filas.next()) {
                lista.agregar(new Usuario(filas.getString("usuario"), filas.getString("contrasena"),
                        filas.getString("nombre"), filas.getString("puesto"), filas.getString("rol")));
            }
        }
        Usuario[] arreglo = new Usuario[lista.tamanio()];
        Nodo<Usuario> aux = lista.getCabeza();
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = aux.getDato();
            aux = aux.getSiguiente();
        }
        return arreglo;
    }

    public static void insertar(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuarios (usuario, contrasena, nombre, puesto, rol) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement sentencia = Conexion.obtener().prepareStatement(sql)) {
            sentencia.setString(1, usuario.getUsuario());
            sentencia.setString(2, usuario.getContrasena());
            sentencia.setString(3, usuario.getNombre());
            sentencia.setString(4, usuario.getPuesto());
            sentencia.setString(5, usuario.getRol());
            sentencia.executeUpdate();
        }
    }
}
