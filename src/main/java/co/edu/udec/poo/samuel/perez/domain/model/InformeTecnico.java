package co.edu.udec.poo.samuel.perez.domain.model;

public class InformeTecnico extends Articulo {
    private String numeroIdentificacion;
    private String centroPublicacion;
    private int mes;
    private int anio;

    public InformeTecnico(String titulo, String correoContacto, Investigador autor,
                          String numeroIdentificacion, String centroPublicacion, int mes, int anio) {
        super(titulo, correoContacto, autor);
        this.numeroIdentificacion = numeroIdentificacion;
        this.centroPublicacion = centroPublicacion;
        this.mes = mes;
        this.anio = anio;
    }

    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public String getCentroPublicacion() {
        return centroPublicacion;
    }

    public int getMes() {
        return mes;
    }

    @Override
    public int getAnio() {
        return anio;
    }

    @Override
    public String toString() {
        return "[Informe técnico " + numeroIdentificacion + ", " + centroPublicacion
                + ", " + mes + "/" + anio + "] " + super.toString();
    }
}