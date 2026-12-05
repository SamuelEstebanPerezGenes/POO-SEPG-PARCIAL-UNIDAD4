package co.edu.udec.poo.samuel.perez.domain.model;

import java.time.LocalDate;

public abstract class Congreso {
    private String nombre;
    private int edicion;
    private String ciudad;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Frecuencia frecuencia;

    public Congreso(String nombre, int edicion, String ciudad,
                    LocalDate fechaInicio, LocalDate fechaFin, Frecuencia frecuencia) {
        this.nombre = nombre;
        this.edicion = edicion;
        this.ciudad = ciudad;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.frecuencia = frecuencia;
    }

    public abstract String getTipo();

    public String getPais() {
        return "No aplica";
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdicion() {
        return edicion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public Frecuencia getFrecuencia() {
        return frecuencia;
    }

    @Override
    public String toString() {
        return nombre + " (" + getTipo() + ", edición " + edicion + ", " + ciudad
                + ", del " + fechaInicio + " al " + fechaFin + ", " + frecuencia + ")";
    }
}