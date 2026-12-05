package co.edu.udec.poo.samuel.perez.domain.model;

import java.time.LocalDate;

public class CongresoNacional extends Congreso {

    public CongresoNacional(String nombre, int edicion, String ciudad,
                            LocalDate fechaInicio, LocalDate fechaFin, Frecuencia frecuencia) {
        super(nombre, edicion, ciudad, fechaInicio, fechaFin, frecuencia);
    }

    @Override
    public String getTipo() {
        return "Nacional";
    }
}