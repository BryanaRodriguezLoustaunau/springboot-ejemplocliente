package ort.da.ejemplocliente.modelo;

public class Cliente {
    private long cedula;
    private String nombre;

    // Constructor vacío (necesario para el GET)
    public Cliente() {
    }

    // Constructor con parámetros (necesario para el POST)
    public Cliente(long cedula, String nombre) {
        this.cedula = cedula;
        this.nombre = nombre;
    }

    // Getters y Setters
    public long getCedula() {
        return cedula;
    }

    public void setCedula(long cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
