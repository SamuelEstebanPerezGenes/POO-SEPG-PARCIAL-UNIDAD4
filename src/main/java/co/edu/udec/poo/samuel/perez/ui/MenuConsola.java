package co.edu.udec.poo.samuel.perez.ui;

import co.edu.udec.poo.samuel.perez.domain.model.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class MenuConsola {
    private final SistemaBibliografico sistema;
    private final Scanner scanner;

    public MenuConsola(SistemaBibliografico sistema) {
        this.sistema = sistema;
        this.scanner = new Scanner(System.in);
    }

    // ================= MENÚ PRINCIPAL =================
    public void iniciar() {
        int opcion;
        do {
            System.out.println();
            System.out.println("===== SISTEMA BIBLIOGRÁFICO =====");
            System.out.println("1. Registrar investigador");
            System.out.println("2. Registrar revista");
            System.out.println("3. Registrar congreso");
            System.out.println("4. Registrar artículo");
            System.out.println("5. Listar artículos");
            System.out.println("6. Listar investigadores");
            System.out.println("7. Listar revistas");
            System.out.println("8. Listar congresos");
            System.out.println("9. Consultas");
            System.out.println("0. Salir");
            opcion = leerEntero("Opción: ");
            switch (opcion) {
                case 1 -> registrarInvestigador();
                case 2 -> registrarRevista();
                case 3 -> registrarCongreso();
                case 4 -> registrarArticulo();
                case 5 -> mostrarLista(sistema.listarArticulos(), "No hay artículos registrados.");
                case 6 -> mostrarLista(sistema.listarAutores(), "No hay investigadores registrados.");
                case 7 -> mostrarLista(sistema.listarRevistas(), "No hay revistas registradas.");
                case 8 -> mostrarLista(sistema.listarCongresos(), "No hay congresos registrados.");
                case 9 -> menuConsultas();
                case 0 -> System.out.println("¡Hasta pronto!");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    // ================= CONSULTAS =================
    private void menuConsultas() {
        int opcion;
        do {
            System.out.println();
            System.out.println("----- CONSULTAS -----");
            System.out.println("1. Buscar artículo por título");
            System.out.println("2. Artículos por autor");
            System.out.println("3. Artículos disponibles en el grupo (con copia)");
            System.out.println("4. Artículos por palabra clave");
            System.out.println("5. Informes técnicos por número de identificación");
            System.out.println("6. Artículos de congresos internacionales");
            System.out.println("7. Artículos de congresos nacionales");
            System.out.println("8. Artículos por país del congreso");
            System.out.println("9. Artículos por centro de trabajo de los autores");
            System.out.println("10. Artículos por año de publicación");
            System.out.println("0. Volver");
            opcion = leerEntero("Opción: ");
            switch (opcion) {
                case 1 -> {
                    Articulo a = sistema.buscarPorTitulo(leerTexto("Título: "));
                    System.out.println(a != null ? a : "No se encontró ningún artículo con ese título.");
                }
                case 2 -> mostrarLista(sistema.articulosPorAutor(leerTexto("Nombre del autor: ")),
                        "No hay artículos de ese autor.");
                case 3 -> mostrarLista(sistema.articulosDisponibles(),
                        "No hay artículos con copia en el grupo.");
                case 4 -> mostrarLista(sistema.buscarPorPalabraClave(leerTexto("Palabra clave: ")),
                        "No hay artículos con esa palabra clave.");
                case 5 -> mostrarLista(sistema.informesPorNumero(leerTexto("Número de identificación: ")),
                        "No hay informes con ese número.");
                case 6 -> mostrarLista(sistema.articulosCongresoInternacional(),
                        "No hay artículos de congresos internacionales.");
                case 7 -> mostrarLista(sistema.articulosCongresoNacional(),
                        "No hay artículos de congresos nacionales.");
                case 8 -> mostrarLista(sistema.articulosPorPais(leerTexto("País: ")),
                        "No hay artículos presentados en ese país.");
                case 9 -> mostrarLista(sistema.articulosPorCentroTrabajo(leerTexto("Centro de trabajo: ")),
                        "No hay artículos de autores de ese centro.");
                case 10 -> mostrarLista(sistema.articulosPorAnio(leerEntero("Año: ")),
                        "No hay artículos de ese año.");
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    // ================= REGISTROS =================
    private void registrarInvestigador() {
        String nombre = leerTexto("Nombre: ");
        String centro = leerTexto("Centro de trabajo: ");
        String correo = leerTexto("Correo electrónico: ");
        Investigador investigador = new Investigador(nombre, centro, correo);
        String temas = leerOpcional("Temas de investigación (separados por coma, Enter para omitir): ");
        for (String tema : temas.split(",")) {
            if (!tema.isBlank()) {
                investigador.agregarTema(tema.trim());
            }
        }
        sistema.registrarInvestigador(investigador);
        System.out.println("Investigador registrado.");
    }

    private void registrarRevista() {
        String nombre = leerTexto("Nombre de la revista: ");
        String editor = leerTexto("Editor: ");
        int anioInicio = leerEntero("Año de inicio de publicación: ");
        Frecuencia frecuencia = leerFrecuencia();
        Revista revista = new Revista(nombre, editor, anioInicio, frecuencia);
        String temas = leerOpcional("Temas de la revista (separados por coma, Enter para omitir): ");
        for (String tema : temas.split(",")) {
            if (!tema.isBlank()) {
                revista.agregarTema(tema.trim());
            }
        }
        sistema.registrarRevista(revista);
        System.out.println("Revista registrada.");
    }

    private void registrarCongreso() {
        System.out.println("1. Nacional   2. Internacional");
        int tipo = leerEnteroEnRango("Tipo de congreso: ", 1, 2);
        String nombre = leerTexto("Nombre del congreso: ");
        int edicion = leerEntero("Edición: ");
        String ciudad = leerTexto("Ciudad: ");
        LocalDate inicio = leerFecha("Fecha de inicio (aaaa-mm-dd): ");
        LocalDate fin = leerFecha("Fecha de fin (aaaa-mm-dd): ");
        Frecuencia frecuencia = leerFrecuencia();
        Congreso congreso;
        if (tipo == 1) {
            congreso = new CongresoNacional(nombre, edicion, ciudad, inicio, fin, frecuencia);
        } else {
            String pais = leerTexto("País: ");
            int anioPrimera = leerEntero("Año de la primera celebración: ");
            congreso = new CongresoInternacional(nombre, edicion, ciudad, inicio, fin, frecuencia,
                    pais, anioPrimera);
        }
        sistema.registrarCongreso(congreso);
        System.out.println("Congreso registrado.");
    }

    private void registrarArticulo() {
        if (sistema.listarAutores().isEmpty()) {
            System.out.println("Primero debes registrar al menos un investigador.");
            return;
        }
        System.out.println("1. Informe técnico   2. Artículo de congreso   3. Artículo de revista");
        int tipo = leerEnteroEnRango("Tipo de artículo: ", 1, 3);

        Congreso congreso = null;
        Revista revista = null;
        if (tipo == 2) {
            System.out.println("Elige el congreso:");
            congreso = seleccionar(sistema.listarCongresos(), "congresos");
            if (congreso == null) {
                return;
            }
        } else if (tipo == 3) {
            System.out.println("Elige la revista:");
            revista = seleccionar(sistema.listarRevistas(), "revistas");
            if (revista == null) {
                return;
            }
        }

        String titulo = leerTexto("Título: ");
        String correo = leerTexto("Correo de contacto: ");
        System.out.println("Elige el autor principal:");
        Investigador autor = seleccionar(sistema.listarAutores(), "investigadores");
        if (autor == null) {
            return;
        }

        Articulo articulo;
        if (tipo == 1) {
            String numero = leerTexto("Número de identificación: ");
            String centro = leerTexto("Centro de publicación: ");
            int mes = leerEnteroEnRango("Mes (1-12): ", 1, 12);
            int anio = leerEntero("Año: ");
            articulo = new InformeTecnico(titulo, correo, autor, numero, centro, mes, anio);
        } else if (tipo == 2) {
            articulo = new ArticuloCongreso(titulo, correo, autor, congreso);
        } else {
            int numeroRevista = leerEntero("Número de la revista: ");
            int paginaInicial = leerEntero("Página inicial: ");
            int paginaFinal = leerEntero("Página final: ");
            int anio = leerEntero("Año de publicación: ");
            articulo = new ArticuloRevista(titulo, correo, autor, revista, numeroRevista,
                    paginaInicial, paginaFinal, anio);
        }

        String claves = leerTexto("Palabras clave (separadas por coma): ");
        for (String palabra : claves.split(",")) {
            if (!palabra.isBlank()) {
                articulo.agregarPalabraClave(palabra.trim());
            }
        }

        while (leerSiNo("¿Agregar otro autor? (s/n): ")) {
            Investigador otro = seleccionar(sistema.listarAutores(), "investigadores");
            if (otro != null && !articulo.getAutores().contains(otro)) {
                articulo.agregarAutor(otro);
            }
        }

        if (leerSiNo("¿El grupo tiene copia del artículo? (s/n): ")) {
            System.out.println("1. Estantería del laboratorio   2. Despacho de un investigador");
            int ubicacion = leerEnteroEnRango("Ubicación: ", 1, 2);
            if (ubicacion == 1) {
                articulo.registrarCopia(TipoUbicacion.ESTANTERIA_LABORATORIO, null);
            } else {
                System.out.println("¿En el despacho de quién?");
                Investigador dueno = seleccionar(sistema.listarAutores(), "investigadores");
                if (dueno != null) {
                    articulo.registrarCopia(TipoUbicacion.DESPACHO_INVESTIGADOR, dueno);
                }
            }
        }

        sistema.registrarArticulo(articulo);
        System.out.println("Artículo registrado.");
    }

    // ================= MÉTODOS DE APOYO =================
    private void mostrarLista(List<?> lista, String mensajeVacio) {
        if (lista.isEmpty()) {
            System.out.println(mensajeVacio);
            return;
        }
        for (Object elemento : lista) {
            System.out.println("- " + elemento);
        }
    }

    private <T> T seleccionar(List<T> lista, String nombre) {
        if (lista.isEmpty()) {
            System.out.println("No hay " + nombre + " registrados. Regístralos primero.");
            return null;
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + ". " + lista.get(i));
        }
        int numero = leerEntero("Número: ");
        if (numero < 1 || numero > lista.size()) {
            System.out.println("Número fuera de rango.");
            return null;
        }
        return lista.get(numero - 1);
    }

    private Frecuencia leerFrecuencia() {
        Frecuencia[] valores = Frecuencia.values();
        for (int i = 0; i < valores.length; i++) {
            System.out.println((i + 1) + ". " + valores[i]);
        }
        return valores[leerEnteroEnRango("Frecuencia: ", 1, valores.length) - 1];
    }

    private String leerTexto(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("Este campo es obligatorio.");
            }
        } while (texto.isEmpty());
        return texto;
    }

    private String leerOpcional(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Escribe un número entero válido.");
            }
        }
    }

    private int leerEnteroEnRango(String mensaje, int minimo, int maximo) {
        int numero;
        do {
            numero = leerEntero(mensaje);
            if (numero < minimo || numero > maximo) {
                System.out.println("Debe estar entre " + minimo + " y " + maximo + ".");
            }
        } while (numero < minimo || numero > maximo);
        return numero;
    }

    private LocalDate leerFecha(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Fecha no válida. Usa el formato aaaa-mm-dd (por ejemplo 2024-05-20).");
            }
        }
    }

    private boolean leerSiNo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String respuesta = scanner.nextLine().trim().toLowerCase();
            if (respuesta.equals("s")) {
                return true;
            }
            if (respuesta.equals("n")) {
                return false;
            }
            System.out.println("Responde s o n.");
        }
    }
}