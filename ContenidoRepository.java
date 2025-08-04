package uni1a.repository;

import java.util.List;
import uni1a.model.ContenidoAudiovisual;

public interface ContenidoRepository {
    /**
     * Devuelve todos los contenidos almacenados.
     */
    List<ContenidoAudiovisual> findAll();

    /**
     * Guarda un nuevo contenido en el repositorio.
     */
    void save(ContenidoAudiovisual contenido);
}