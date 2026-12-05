package co.edu.udec.poo.samuel.perez.domain.model;

public class ArticuloCongreso extends Articulo {
    private Congreso congreso;

    public ArticuloCongreso(String titulo, String correoContacto, Investigador autor, Congreso congreso) {
        super(titulo, correoContacto, autor);
        this.congreso = congreso;
    }

    public Congreso getCongreso() {
        return congreso;
    }

    @Override
    public int getAnio() {
        return congreso.getFechaInicio().getYear();
    }

    @Override
    public String toString() {
        return "[Congreso: " + congreso.getNombre() + "] " + super.toString();
    }
}