package mx.edu.utez.sgchv.servicio;

import mx.edu.utez.sgchv.modelo.Catalogos;

import java.time.Year;

public class Validaciones {
    private static final String LETRA = "A-Za-zÁÉÍÓÚÜÑáéíóúüñ";

    private static final String NOMBRE = "[" + LETRA + "]+( [" + LETRA + "]+)+";
    private static final String DIRECCION = "[" + LETRA + "0-9 .,#/°-]+";
    private static final String MARCA = "[" + LETRA + "]+([ -][" + LETRA + "]+)*";
    private static final String MODELO = "[" + LETRA + "0-9]+([ -][" + LETRA + "0-9]+)*";
    private static final String COLOR = "[" + LETRA + "]+( [" + LETRA + "]+)*";
    private static final String MOTOR = "[" + LETRA + "0-9 .,/-]+";
    private static final String TEXTO_LIBRE = "[" + LETRA + "0-9 \\r\\n.,;:¿?¡!()%/-]*";
    private static final String VIN = "[A-HJ-NPR-Z0-9]{17}";
    private static final String PLACAS = "[A-Z0-9]+(-[A-Z0-9]+)*";

    public static String limpiar(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.trim().replaceAll("[ \\t]+", " ");
    }

    public static int entero(String texto, int porDefecto) {
        if (texto == null || !texto.trim().matches("[0-9]{1,9}")) {
            return porDefecto;
        }
        return Integer.parseInt(texto.trim());
    }

    private static boolean tieneLetras(String texto) {
        return texto.matches(".*[" + LETRA + "].*");
    }

    public static String validarCliente(String nombre, String direccion, String codigoPostal,
                                        String celular, String emergencia) {
        if (nombre.isEmpty()) {
            return "Escribe el nombre completo del cliente.";
        }
        if (!nombre.matches(NOMBRE)) {
            return "El nombre solo puede tener letras y debe incluir nombre y apellido (por ejemplo: Juan Pérez).";
        }
        if (nombre.length() < 5 || nombre.length() > 100) {
            return "El nombre debe tener entre 5 y 100 caracteres.";
        }
        if (direccion.length() < 10 || direccion.length() > 200) {
            return "La dirección debe tener entre 10 y 200 caracteres (calle, número y colonia).";
        }
        if (!direccion.matches(DIRECCION) || !tieneLetras(direccion)) {
            return "La dirección solo puede tener letras, números, espacios y los signos . , # - / °";
        }
        if (!codigoPostal.matches("[0-9]{5}") || codigoPostal.startsWith("00")) {
            return "El código postal debe tener 5 dígitos (por ejemplo 62000).";
        }
        String errorCelular = validarTelefono(celular, "El teléfono celular");
        if (errorCelular != null) {
            return errorCelular;
        }
        String errorEmergencia = validarTelefono(emergencia, "El número de emergencias");
        if (errorEmergencia != null) {
            return errorEmergencia;
        }
        if (Taller.soloNumeros(emergencia).equals(Taller.soloNumeros(celular))) {
            return "El número de emergencias debe ser distinto al celular del cliente.";
        }
        return null;
    }

    private static String validarTelefono(String telefono, String campo) {
        if (!telefono.matches("[0-9 -]*") || Taller.soloNumeros(telefono).length() != 10) {
            return campo + " debe tener exactamente 10 dígitos, solo números.";
        }
        if (Taller.soloNumeros(telefono).startsWith("0")) {
            return campo + " no puede empezar con 0.";
        }
        return null;
    }

    public static String validarVehiculo(String marca, String modelo, int anio, String transmision,
                                         String vin, String placas, String color, String tipoMotor) {
        if (!marca.matches(MARCA) || marca.length() < 2 || marca.length() > 40) {
            return "La marca solo puede tener letras, espacios o guiones (de 2 a 40 caracteres).";
        }
        if (!modelo.matches(MODELO) || modelo.length() > 40) {
            return "El modelo solo puede tener letras, números, espacios o guiones (máximo 40 caracteres).";
        }
        int anioMaximo = Year.now().getValue() + 1;
        if (anio < 1950 || anio > anioMaximo) {
            return "El año de fabricación debe estar entre 1950 y " + anioMaximo + ".";
        }
        if (!estaEnCatalogo(transmision, Catalogos.TRANSMISIONES)) {
            return "Selecciona un tipo de transmisión de la lista.";
        }
        if (!vin.matches(VIN)) {
            return "El número de serie (VIN) debe tener exactamente 17 letras o números, sin I, O ni Q.";
        }
        String placasSinGuiones = placas.replace("-", "");
        if (!placas.matches(PLACAS) || placasSinGuiones.length() < 5 || placasSinGuiones.length() > 8) {
            return "Las placas deben tener de 5 a 8 letras o números; los guiones solo pueden ir entre ellos (por ejemplo PRM-123-A).";
        }
        if (!placasSinGuiones.matches(".*[0-9].*")) {
            return "Las placas deben tener al menos un número.";
        }
        if (!color.matches(COLOR) || color.length() < 3 || color.length() > 30) {
            return "El color solo puede tener letras y espacios (de 3 a 30 caracteres).";
        }
        if (!tipoMotor.matches(MOTOR) || tipoMotor.length() < 2 || tipoMotor.length() > 60) {
            return "El tipo de motor solo puede tener letras, números, espacios y los signos . , - / (de 2 a 60 caracteres).";
        }
        return null;
    }

    private static boolean estaEnCatalogo(String valor, String[] catalogo) {
        for (int i = 0; i < catalogo.length; i++) {
            if (catalogo[i].equals(valor)) {
                return true;
            }
        }
        return false;
    }

    public static String validarIngreso(int kilometraje, int kilometrajeAnterior, int combustible,
                                        String falla, String observaciones) {
        if (kilometraje < 0 || kilometraje > 2000000) {
            return "El kilometraje debe ser un número entero entre 0 y 2,000,000.";
        }
        if (kilometraje < kilometrajeAnterior) {
            return "El kilometraje no puede ser menor al de la visita anterior ("
                    + String.format("%,d", kilometrajeAnterior) + " km).";
        }
        if (combustible < 0 || combustible >= Catalogos.NIVELES_COMBUSTIBLE.length) {
            return "Selecciona el nivel de combustible.";
        }
        String errorFalla = validarTextoLibre(falla, "La descripción de la falla", 5, 1000);
        if (errorFalla != null) {
            return errorFalla;
        }
        if (!observaciones.isEmpty()) {
            return validarTextoLibre(observaciones, "Las observaciones", 3, 1000);
        }
        return null;
    }

    public static boolean posicionesValidas(int[] valores, int limite) {
        for (int i = 0; i < valores.length; i++) {
            if (valores[i] < 0 || valores[i] >= limite) {
                return false;
            }
        }
        return true;
    }

    public static String validarTrabajo(String trabajo) {
        return validarTextoLibre(trabajo, "La descripción del trabajo realizado", 10, 2000);
    }

    private static String validarTextoLibre(String texto, String campo, int minimo, int maximo) {
        if (texto.length() < minimo || texto.length() > maximo) {
            return campo + " debe tener entre " + minimo + " y " + maximo + " caracteres.";
        }
        if (!tieneLetras(texto)) {
            return campo + " debe tener texto, no solo números o signos.";
        }
        if (!texto.matches(TEXTO_LIBRE)) {
            return campo + " solo puede tener letras, números, espacios y los signos . , ; : ( ) - / ¿ ? ¡ ! %";
        }
        return null;
    }

    public static boolean usuarioValido(String usuario) {
        return usuario.matches("[A-Za-z0-9]{1,30}");
    }
}
