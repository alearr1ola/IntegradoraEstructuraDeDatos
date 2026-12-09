package mx.edu.utez.sgchv.modelo;

import mx.edu.utez.sgchv.estructuras.ListaEnlazada;

import java.io.Serializable;

public class Cliente implements Serializable {
    private String id;
    private String nombreCompleto;
    private String direccion;
    private String codigoPostal;
    private String telefonoCelular;
    private String telefonoEmergencia;
    private String fechaRegistro;
    private ListaEnlazada<Vehiculo> vehiculos = new ListaEnlazada<>();

    public Cliente(String id, String nombreCompleto, String direccion, String codigoPostal,
                   String telefonoCelular, String telefonoEmergencia, String fechaRegistro) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.direccion = direccion;
        this.codigoPostal = codigoPostal;
        this.telefonoCelular = telefonoCelular;
        this.telefonoEmergencia = telefonoEmergencia;
        this.fechaRegistro = fechaRegistro;
    }

    public String getId() {
        return id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getTelefonoCelular() {
        return telefonoCelular;
    }

    public void setTelefonoCelular(String telefonoCelular) {
        this.telefonoCelular = telefonoCelular;
    }

    public String getTelefonoEmergencia() {
        return telefonoEmergencia;
    }

    public void setTelefonoEmergencia(String telefonoEmergencia) {
        this.telefonoEmergencia = telefonoEmergencia;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public ListaEnlazada<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public int getCantidadVehiculos() {
        return vehiculos.tamanio();
    }
}
