package mx.edu.utez.sgchv.datos;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.sql.Statement;

public class EsquemaBD {
    private static final int ERROR_YA_EXISTE = 955;

    public static void crearTablas() throws SQLException {
        String[] instrucciones = leerScript().split(";");
        try (Statement sentencia = Conexion.obtener().createStatement()) {
            for (int i = 0; i < instrucciones.length; i++) {
                String sql = instrucciones[i].trim();
                if (sql.isEmpty()) {
                    continue;
                }
                try {
                    sentencia.execute(sql);
                } catch (SQLException e) {
                    if (e.getErrorCode() != ERROR_YA_EXISTE) {
                        throw e;
                    }
                }
            }
        }
    }

    private static String leerScript() throws SQLException {
        try (InputStream entrada = EsquemaBD.class.getResourceAsStream("/sql/esquema.sql")) {
            if (entrada == null) {
                throw new SQLException("No se encontró sql/esquema.sql");
            }
            String[] lineas = new String(entrada.readAllBytes(), StandardCharsets.UTF_8).split("\n");
            StringBuilder script = new StringBuilder();
            for (int i = 0; i < lineas.length; i++) {
                if (!lineas[i].trim().startsWith("--")) {
                    script.append(lineas[i]).append("\n");
                }
            }
            return script.toString();
        } catch (IOException e) {
            throw new SQLException("No se pudo leer sql/esquema.sql: " + e.getMessage());
        }
    }
}
