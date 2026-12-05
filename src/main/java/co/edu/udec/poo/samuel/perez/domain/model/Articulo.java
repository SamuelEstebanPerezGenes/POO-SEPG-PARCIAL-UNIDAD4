package co.edu.udec.poo.samuel.perez.domain.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Articulo {
    private String titulo;
    private List<String> palabrasClave;
    private String correoContacto;
    private boolean tieneCopia;
    private TipoUbicacion ubicacion;
    private Investigador despacho;
    private List<Investigador> autores;

    public Articulo(String titulo, String correoContacto, Investigador autor) {
        this.titulo = titulo;
        this.correoContacto = correoContacto;
        this.palabrasClave = new ArrayList<>();
        this.autores = new ArrayList<>();
        this.autores.add(autor);
        this.tieneCopia = false;
    }

    public abstract int getAnio();

    public void agregarAutor(Investigador i) {
        autores.add(i);
    }

    public void agregarPalabraClave(String palabra) {
        palabrasClave.add(palabra);
    }

    public boolean tienePalabraClave(String p) {
        for (String palabra : palabrasClave) {
            if (palabra.equalsIgnoreCase(p)) {
                return true;
            }
        }
        return false;
    }

    public void registrarCopia(TipoUbicacion ubicacion, Investigador despacho) {
        this.tieneCopia = true;
        this.ubicacion = ubicacion;
        if (ubicacion == TipoUbicacion.DESPACHO_INVESTIGADOR) {
            this.despacho = despacho;
        } else {
            this.despacho = null;
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public List<String> getPalabrasClave() {
        return palabrasClave;
    }

    public String getCorreoContacto() {
        return correoContacto;
    }

    public boolean isTieneCopia() {
        return tieneCopia;
    }

    public TipoUbicacion getUbicacion() {
        return ubicacion;
    }

    public Investigador getDespacho() {
        return despacho;
    }

    public List<Investigador> getAutores() {
        return autores;
    }

    @Override
    public String toString() {
        String texto = titulo + " | autores: " + autores + " | palabras clave: " + palabrasClave
                + " | contacto: " + correoContacto + " | año: " + getAnio();
        if (tieneCopia) {
            texto += " | copia en: " + ubicacion;
            if (despacho != null) {
                texto += " (despacho de " + despacho.getNombre() + ")";
            }
        } else {
            texto += " | sin copia";
        }
        return texto;
    }
}