package co.edu.udec.poo.samuel.perez.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Investigador {
    private String nombre;
    private String centroTrabajo;
    private String correo;
    private List<String> temas;

    public Investigador(String nombre, String centroTrabajo, String correo) {
        this.nombre = nombre;
        this.centroTrabajo = centroTrabajo;
        this.correo = correo;
        this.temas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getCentroTrabajo() {
        return centroTrabajo;
    }

    public String getCorreo() {
        return correo;
    }

    public List<String> getTemas() {
        return temas;
    }

    public void agregarTema(String tema) {
        temas.add(tema);
    }

    @Override
    public String toString() {
        return nombre + " (" + centroTrabajo + ", " + correo + ")";
    }
}