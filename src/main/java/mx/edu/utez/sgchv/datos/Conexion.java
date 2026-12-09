package mx.edu.utez.sgchv.datos;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Conexion {
    private static Connection conexion;

    public static synchronized Connection obtener() throws SQLException {
        if (conexion == null || !conexion.isValid(5)) {
            conexion = abrir();
        }
        return conexion;
    }

    public static synchronized void cerrar() {
        try {
            if (conexion != null) {
                conexion.close();
            }
        } catch (SQLException e) {
            System.out.println("No se pudo cerrar la conexión: " + e.getMessage());
        }
        conexion = null;
    }

    private static Connection abrir() throws SQLException {
        try {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver de Oracle (ojdbc11). En IntelliJ recarga Maven y haz Build > Rebuild Project.");
        }
        Properties config = leerConfiguracion();
        String url = "jdbc:oracle:thin:@" + config.getProperty("bd.servicio")
                + "?TNS_ADMIN=" + config.getProperty("bd.wallet").replace("\\", "/");
        return DriverManager.getConnection(url, config.getProperty("bd.usuario"), config.getProperty("bd.contrasena"));
    }

    private static Properties leerConfiguracion() throws SQLException {
        Properties config = new Properties();
        try (InputStream entrada = Conexion.class.getResourceAsStream("/bd.properties")) {
            if (entrada == null) {
                throw new SQLException("Falta el archivo src/main/resources/bd.properties. "
                        + "Cópialo de bd.properties.ejemplo y escribe tus datos de acceso.");
            }
            config.load(entrada);
        } catch (IOException e) {
            throw new SQLException("No se pudo leer bd.properties: " + e.getMessage());
        }
        String[] obligatorias = {"bd.wallet", "bd.servicio", "bd.usuario", "bd.contrasena"};
        for (int i = 0; i < obligatorias.length; i++) {
            String valor = config.getProperty(obligatorias[i]);
            if (valor == null || valor.trim().isEmpty()) {
                throw new SQLException("En bd.properties falta el valor de " + obligatorias[i] + ".");
            }
            config.setProperty(obligatorias[i], valor.trim());
        }
        return config;
    }
}
