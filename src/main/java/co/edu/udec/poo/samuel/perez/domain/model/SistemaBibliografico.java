package co.edu.udec.poo.samuel.perez.domain.model;

import java.util.ArrayList;
import java.util.List;

public class SistemaBibliografico {
    private List<Articulo> articulos;
    private List<Investigador> investigadores;
    private List<Revista> revistas;
    private List<Congreso> congresos;

    public SistemaBibliografico() {
        this.articulos = new ArrayList<>();
        this.investigadores = new ArrayList<>();
        this.revistas = new ArrayList<>();
        this.congresos = new ArrayList<>();
    }

    // ---------- Registro ----------
    public void registrarArticulo(Articulo a) {
        articulos.add(a);
    }

    public void registrarInvestigador(Investigador i) {
        investigadores.add(i);
    }

    public void registrarRevista(Revista r) {
        revistas.add(r);
    }

    public void registrarCongreso(Congreso c) {
        congresos.add(c);
    }

    // ---------- Listados ----------
    public List<Articulo> listarArticulos() {
        return new ArrayList<>(articulos);
    }

    public List<Investigador> listarAutores() {
        return new ArrayList<>(investigadores);
    }

    public List<Revista> listarRevistas() {
        return new ArrayList<>(revistas);
    }

    public List<Congreso> listarCongresos() {
        return new ArrayList<>(congresos);
    }

    // ---------- Búsquedas ----------
    public Articulo buscarPorTitulo(String t) {
        for (Articulo a : articulos) {
            if (a.getTitulo().equalsIgnoreCase(t)) {
                return a;
            }
        }
        return null;
    }

    public List<Articulo> articulosPorAutor(String n) {
        List<Articulo> resultado = new ArrayList<>();
        for (Articulo a : articulos) {
            for (Investigador autor : a.getAutores()) {
                if (autor.getNombre().equalsIgnoreCase(n)) {
                    resultado.add(a);
                    break;
                }
            }
        }
        return resultado;
    }

    public List<Articulo> articulosDisponibles() {
        List<Articulo> resultado = new ArrayList<>();
        for (Articulo a : articulos) {
            if (a.isTieneCopia()) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    public List<Articulo> buscarPorPalabraClave(String p) {
        List<Articulo> resultado = new ArrayList<>();
        for (Articulo a : articulos) {
            if (a.tienePalabraClave(p)) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    public List<InformeTecnico> informesPorNumero(String n) {
        List<InformeTecnico> resultado = new ArrayList<>();
        for (Articulo a : articulos) {
            if (a instanceof InformeTecnico informe
                    && informe.getNumeroIdentificacion().equalsIgnoreCase(n)) {
                resultado.add(informe);
            }
        }
        return resultado;
    }

    public List<Articulo> articulosCongresoInternacional() {
        List<Articulo> resultado = new ArrayList<>();
        for (Articulo a : articulos) {
            if (a instanceof ArticuloCongreso ac && ac.getCongreso() instanceof CongresoInternacional) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    public List<Articulo> articulosCongresoNacional() {
        List<Articulo> resultado = new ArrayList<>();
        for (Articulo a : articulos) {
            if (a instanceof ArticuloCongreso ac && ac.getCongreso() instanceof CongresoNacional) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    public List<Articulo> articulosPorPais(String p) {
        List<Articulo> resultado = new ArrayList<>();
        for (Articulo a : articulos) {
            if (a instanceof ArticuloCongreso ac && ac.getCongreso().getPais().equalsIgnoreCase(p)) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    public List<Articulo> articulosPorCentroTrabajo(String c) {
        List<Articulo> resultado = new ArrayList<>();
        for (Articulo a : articulos) {
            for (Investigador autor : a.getAutores()) {
                if (autor.getCentroTrabajo().equalsIgnoreCase(c)) {
                    resultado.add(a);
                    break;
                }
            }
        }
        return resultado;
    }

    public List<Articulo> articulosPorAnio(int anio) {
        List<Articulo> resultado = new ArrayList<>();
        for (Articulo a : articulos) {
            if (a.getAnio() == anio) {
                resultado.add(a);
            }
        }
        return resultado;
    }
}