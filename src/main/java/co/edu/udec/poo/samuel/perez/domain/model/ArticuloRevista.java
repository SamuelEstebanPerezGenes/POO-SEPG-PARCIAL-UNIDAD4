package co.edu.udec.poo.samuel.perez.domain.model;

public class ArticuloRevista extends Articulo {
    private Revista revista;
    private int numeroRevista;
    private int paginaInicial;
    private int paginaFinal;
    private int anio;

    public ArticuloRevista(String titulo, String correoContacto, Investigador autor,
                           Revista revista, int numeroRevista, int paginaInicial, int paginaFinal, int anio) {
        super(titulo, correoContacto, autor);
        this.revista = revista;
        this.numeroRevista = numeroRevista;
        this.paginaInicial = paginaInicial;
        this.paginaFinal = paginaFinal;
        this.anio = anio;
    }

    public Revista getRevista() {
        return revista;
    }

    public int getNumeroRevista() {
        return numeroRevista;
    }

    public int getPaginaInicial() {
        return paginaInicial;
    }

    public int getPaginaFinal() {
        return paginaFinal;
    }

    @Override
    public int getAnio() {
        return anio;
    }

    @Override
    public String toString() {
        return "[Revista: " + revista.getNombre() + " n.º " + numeroRevista
                + ", págs. " + paginaInicial + "-" + paginaFinal + "] " + super.toString();
    }
}