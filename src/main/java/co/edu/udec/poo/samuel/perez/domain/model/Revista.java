package co.edu.udec.poo.samuel.perez.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Revista {
    private String nombre;
    private String editor;
    private int anioInicio;
    private Frecuencia frecuencia;
    private List<String> temas;

    public Revista(String nombre, String editor, int anioInicio, Frecuencia frecuencia) {
        this.nombre = nombre;
        this.editor = editor;
        this.anioInicio = anioInicio;
        this.frecuencia = frecuencia;
        this.temas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getEditor() {
        return editor;
    }

    public int getAnioInicio() {
        return anioInicio;
    }

    public Frecuencia getFrecuencia() {
        return frecuencia;
    }

    public List<String> getTemas() {
        return temas;
    }

    public void agregarTema(String tema) {
        temas.add(tema);
    }

    @Override
    public String toString() {
        return nombre + " (editor: " + editor + ", desde " + anioInicio + ", " + frecuencia + ")";
    }
}