package mx.edu.utez.sgchv.modelo;

import mx.edu.utez.sgchv.estructuras.ListaEnlazada;

import java.io.Serializable;

public class HojaIngreso implements Serializable {
    private int kilometraje;
    private int nivelCombustible;
    private boolean[] sistemasFuncionan;
    private boolean[] testigosEncendidos;
    private int[] danosCarroceria;
    private int[] estadoNeumaticos;
    private String observaciones;
    private String fechaIngreso;
    private String registradoPor;

    public HojaIngreso(int kilometraje, int nivelCombustible, boolean[] sistemasFuncionan,
                       boolean[] testigosEncendidos, int[] danosCarroceria, int[] estadoNeumaticos,
                       String observaciones, String fechaIngreso, String registradoPor) {
        this.kilometraje = kilometraje;
        this.nivelCombustible = nivelCombustible;
        this.sistemasFuncionan = sistemasFuncionan;
        this.testigosEncendidos = testigosEncendidos;
        this.danosCarroceria = danosCarroceria;
        this.estadoNeumaticos = estadoNeumaticos;
        this.observaciones = observaciones;
        this.fechaIngreso = fechaIngreso;
        this.registradoPor = registradoPor;
    }

    public static HojaIngreso enBlanco() {
        boolean[] sistemas = new boolean[Catalogos.SISTEMAS.length];
        for (int i = 0; i < sistemas.length; i++) {
            sistemas[i] = true;
        }
        boolean[] testigos = new boolean[Catalogos.TESTIGOS.length];
        int[] danos = new int[Catalogos.ZONAS_CARROCERIA.length];
        int[] neumaticos = new int[Catalogos.NEUMATICOS.length];
        return new HojaIngreso(0, -1, sistemas, testigos, danos, neumaticos, "", "", "");
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public int getNivelCombustible() {
        return nivelCombustible;
    }

    public boolean[] getSistemasFuncionan() {
        return sistemasFuncionan;
    }

    public boolean[] getTestigosEncendidos() {
        return testigosEncendidos;
    }

    public int[] getDanosCarroceria() {
        return danosCarroceria;
    }

    public int[] getEstadoNeumaticos() {
        return estadoNeumaticos;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public String getRegistradoPor() {
        return registradoPor;
    }

    public String getKilometrajeTexto() {
        return String.format("%,d km", kilometraje);
    }

    public String getNivelCombustibleTexto() {
        if (nivelCombustible < 0 || nivelCombustible >= Catalogos.NIVELES_COMBUSTIBLE.length) {
            return "";
        }
        return Catalogos.NIVELES_COMBUSTIBLE[nivelCombustible];
    }

    public int getCantidadDanos() {
        int total = 0;
        for (int i = 0; i < danosCarroceria.length; i++) {
            if (danosCarroceria[i] != 0) {
                total++;
            }
        }
        return total;
    }

    public int getCantidadTestigosEncendidos() {
        int total = 0;
        for (int i = 0; i < testigosEncendidos.length; i++) {
            if (testigosEncendidos[i]) {
                total++;
            }
        }
        return total;
    }

    public Object[] getDanosTexto() {
        ListaEnlazada<String> textos = new ListaEnlazada<>();
        for (int i = 0; i < danosCarroceria.length; i++) {
            int tipo = danosCarroceria[i];
            if (tipo > 0 && tipo < Catalogos.TIPOS_DANO.length) {
                textos.agregar(Catalogos.ZONAS_CARROCERIA[i] + ": " + Catalogos.TIPOS_DANO[tipo]);
            }
        }
        return textos.aArreglo();
    }
}
