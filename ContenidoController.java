package uni1a.controller;

import java.util.List;
import uni1a.model.ContenidoAudiovisual;
import uni1a.service.ContenidoService;
import uni1a.view.ConsoleView;

public class ContenidoController {
    private final ContenidoService service;
    private final ConsoleView view;

    public ContenidoController(ContenidoService service, ConsoleView view) {
        this.service = service;
        this.view = view;
    }

    public void run() {
        view.iniciar(this);
    }

    public void onAgregar() {
        int tipo = view.solicitarTipo();

        switch (tipo) {
            case 1:
                service.agregar(view.solicitarPelicula());
                break;
            case 2:
                service.agregar(view.solicitarSerie());
                break;
            case 3:
                service.agregar(view.solicitarDocumental());
                break;
            default:
                System.out.println("Tipo no reconocido.\n");
        }
    }

    public void onMostrar() {
        List<ContenidoAudiovisual> lista = service.obtenerTodos();
        view.mostrarContenidos(lista);
    }
}