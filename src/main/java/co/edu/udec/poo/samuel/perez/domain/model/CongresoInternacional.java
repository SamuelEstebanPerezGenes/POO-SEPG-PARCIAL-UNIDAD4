package co.edu.udec.poo.samuel.perez.domain.model;

import java.time.LocalDate;

public class CongresoInternacional extends Congreso {
    private String pais;
    private int anioPrimeraCelebracion;

    public CongresoInternacional(String nombre, int edicion, String ciudad,
                                 LocalDate fechaInicio, LocalDate fechaFin, Frecuencia frecuencia,
                                 String pais, int anioPrimeraCelebracion) {
        super(nombre, edicion, ciudad, fechaInicio, fechaFin, frecuencia);
        this.pais = pais;
        this.anioPrimeraCelebracion = anioPrimeraCelebracion;
    }

    public int getAnioPrimeraCelebracion() {
        return anioPrimeraCelebracion;
    }

    @Override
    public String getTipo() {
        return "Internacional";
    }

    @Override
    public String getPais() {
        return pais;
    }
}