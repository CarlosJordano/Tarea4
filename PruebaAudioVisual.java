package poo;

import uni1a.repository.ContenidoFactory;
import uni1a.repository.ContenidoCsvRepository;
import uni1a.service.ContenidoService;
import uni1a.view.ConsoleView;
import uni1a.controller.ContenidoController;
import uni1a.repository.ContenidoRepository;

public class PruebaAudioVisual {
    public static void main(String[] args) {
        ContenidoFactory factory     = new ContenidoFactory();
        ContenidoCsvRepository repo  = new ContenidoCsvRepository("contenidos.csv", factory);
        ContenidoService service     = new ContenidoService((ContenidoRepository) repo);
        ConsoleView view             = new ConsoleView();
        ContenidoController controller = new ContenidoController(service, view);

        controller.run();
    }
}