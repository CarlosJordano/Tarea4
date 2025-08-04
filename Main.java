import uni1a.repository.*;
import uni1a.service.ContenidoService;
import uni1a.controller.ContenidoController;
import uni1a.view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        var factory = new ContenidoFactory();
        var repo    = new ContenidoCsvRepository("contenidos.csv", factory);
        var service = new ContenidoService((ContenidoRepository) repo);
        var view    = new ConsoleView();
        var controller = new ContenidoController(service, view);

        controller.run();
    }
}