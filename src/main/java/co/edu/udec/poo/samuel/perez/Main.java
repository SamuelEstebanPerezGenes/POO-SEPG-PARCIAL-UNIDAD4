package co.edu.udec.poo.samuel.perez;

import co.edu.udec.poo.samuel.perez.domain.model.SistemaBibliografico;
import co.edu.udec.poo.samuel.perez.ui.MenuConsola;

public class Main {
    public static void main(String[] args) {
        SistemaBibliografico sistema = new SistemaBibliografico();
        MenuConsola menu = new MenuConsola(sistema);
        menu.iniciar();
    }
}