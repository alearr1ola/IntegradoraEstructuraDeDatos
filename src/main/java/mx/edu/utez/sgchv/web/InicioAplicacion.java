package mx.edu.utez.sgchv.web;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import mx.edu.utez.sgchv.datos.Conexion;
import mx.edu.utez.sgchv.datos.EsquemaBD;
import mx.edu.utez.sgchv.modelo.Catalogos;
import mx.edu.utez.sgchv.servicio.DatosDeEjemplo;
import mx.edu.utez.sgchv.servicio.Taller;

@WebListener
public class InicioAplicacion implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent evento) {
        try {
            EsquemaBD.crearTablas();
            boolean hayDatos = Taller.cargar();
            if (!hayDatos) {
                DatosDeEjemplo.cargar();
            }
        } catch (Exception e) {
            System.out.println("=== SGCHV: no se pudo conectar a la base de datos ===");
            System.out.println(e.getMessage());
            System.out.println("Revisa src/main/resources/bd.properties (usuario, contraseña y carpeta del wallet).");
            throw new RuntimeException("No se pudo conectar a la base de datos: " + e.getMessage(), e);
        }

        ServletContext aplicacion = evento.getServletContext();
        aplicacion.setAttribute("TRANSMISIONES", Catalogos.TRANSMISIONES);
        aplicacion.setAttribute("NIVELES_COMBUSTIBLE", Catalogos.NIVELES_COMBUSTIBLE);
        aplicacion.setAttribute("SISTEMAS", Catalogos.SISTEMAS);
        aplicacion.setAttribute("TESTIGOS", Catalogos.TESTIGOS);
        aplicacion.setAttribute("ZONAS_CARROCERIA", Catalogos.ZONAS_CARROCERIA);
        aplicacion.setAttribute("TIPOS_DANO", Catalogos.TIPOS_DANO);
        aplicacion.setAttribute("NEUMATICOS", Catalogos.NEUMATICOS);
        aplicacion.setAttribute("ESTADOS_NEUMATICO", Catalogos.ESTADOS_NEUMATICO);
    }

    @Override
    public void contextDestroyed(ServletContextEvent evento) {
        Conexion.cerrar();
    }
}
