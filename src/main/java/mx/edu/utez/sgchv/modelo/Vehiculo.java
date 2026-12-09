package mx.edu.utez.sgchv.modelo;

import mx.edu.utez.sgchv.estructuras.Pila;

import java.io.Serializable;

public class Vehiculo implements Serializable {
    private String placas;
    private String vin;
    private String marca;
    private String modelo;
    private int anio;
    private String transmision;
    private String color;
    private String tipoMotor;
    private String idCliente;
    private Pila<OrdenTrabajo> historial = new Pila<>();

    public Vehiculo(String placas, String vin, String marca, String modelo, int anio,
                    String transmision, String color, String tipoMotor, String idCliente) {
        this.placas = placas;
        this.vin = vin;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.transmision = transmision;
        this.color = color;
        this.tipoMotor = tipoMotor;
        this.idCliente = idCliente;
    }

    public String getPlacas() {
        return placas;
    }

    public String getVin() {
        return vin;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnio() {
        return anio;
    }

    public String getTransmision() {
        return transmision;
    }

    public String getColor() {
        return color;
    }

    public String getTipoMotor() {
        return tipoMotor;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public Pila<OrdenTrabajo> getHistorial() {
        return historial;
    }

    public String getDescripcion() {
        return marca + " " + modelo + " " + anio;
    }

    public int getCantidadVisitas() {
        return historial.tamanio();
    }

    public OrdenTrabajo getUltimaOrden() {
        return historial.verTope();
    }

    public boolean isEnTaller() {
        OrdenTrabajo ultima = historial.verTope();
        return ultima != null && !ultima.isTerminada();
    }
}
