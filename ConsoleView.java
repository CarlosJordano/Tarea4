package uni1a.view;

import java.util.List;
import java.util.Scanner;

import uni1a.controller.ContenidoController;
import uni1a.model.ContenidoAudiovisual;
import uni1a.model.Pelicula;
import uni1a.model.SerieDeTV;
import uni1a.model.Documental;
import uni1a.util.DurationParser;

public class ConsoleView {
    private final Scanner scanner = new Scanner(System.in);

    public void iniciar(ContenidoController controller) {
        while (true) {
            System.out.println("----- Menú de Contenido Audiovisual -----");
            System.out.println("1. Agregar nuevo contenido");
            System.out.println("2. Mostrar todos los contenidos");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            int opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1 -> controller.onAgregar();
                case 2 -> controller.onMostrar();
                case 3 -> {
                    System.out.println("¡Hasta luego!");
                    return;
                }
                default -> System.out.println("Opción inválida.\n");
            }
        }
    }

    public int solicitarTipo() {
        System.out.println("¿Qué tipo deseas agregar?");
        System.out.println("1. Película");
        System.out.println("2. Serie de TV");
        System.out.println("3. Documental");
        System.out.print("Selecciona tipo: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public Pelicula solicitarPelicula() {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        int duracion;
        while (true) {
            System.out.print("Duración (HH:MM): ");
            String texto = scanner.nextLine();
            try {
                duracion = DurationParser.parse(texto);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.print("Género: ");
        String genero = scanner.nextLine();

        System.out.print("Estudio: ");
        String estudio = scanner.nextLine();

        return new Pelicula(titulo, duracion, genero, estudio);
    }

    public SerieDeTV solicitarSerie() {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        int duracion;
        while (true) {
            System.out.print("Duración por episodio (HH:MM): ");
            String texto = scanner.nextLine();
            try {
                duracion = DurationParser.parse(texto);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.print("Género: ");
        String genero = scanner.nextLine();

        System.out.print("Número de temporadas: ");
        int temporadas = Integer.parseInt(scanner.nextLine());

        return new SerieDeTV(titulo, duracion, genero, temporadas);
    }

    public Documental solicitarDocumental() {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        int duracion;
        while (true) {
            System.out.print("Duración (HH:MM): ");
            String texto = scanner.nextLine();
            try {
                duracion = DurationParser.parse(texto);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.print("Género: ");
        String genero = scanner.nextLine();

        System.out.print("Tema del documental: ");
        String tema = scanner.nextLine();

        return new Documental(titulo, duracion, genero, tema);
    }

    public void mostrarContenidos(List<? extends ContenidoAudiovisual> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay contenidos registrados.\n");
            return;
        }
        System.out.println("----- Lista de Contenidos Audiovisuales -----");
        for (ContenidoAudiovisual c : lista) {
            c.mostrarDetalles();
        }
        System.out.println();
    }
}