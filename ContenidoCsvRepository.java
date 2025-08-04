package uni1a.repository;

import uni1a.model.ContenidoAudiovisual;
import uni1a.repository.ContenidoFactory;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ContenidoCsvRepository implements ContenidoRepository {
    private final String filePath;
    private final ContenidoFactory factory;

    public ContenidoCsvRepository(String filePath, ContenidoFactory factory) {
        this.filePath = filePath;
        this.factory  = factory;
    }

    @Override
    public List<ContenidoAudiovisual> findAll() {
        List<ContenidoAudiovisual> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                lista.add(factory.fromCsv(line));
            }
        } catch (FileNotFoundException e) {
            // Si el archivo no existe, devolvemos lista vacía
        } catch (IOException e) {
            System.err.println("Error al leer el CSV: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public void save(ContenidoAudiovisual contenido) {
        // Cargamos todo, agregamos el nuevo y reescribimos el CSV
        List<ContenidoAudiovisual> todos = findAll();
        todos.add(contenido);
        saveAll(todos);
    }

    /**
     * Helper privado que reescribe la lista completa de contenidos en el CSV.
     */
    private void saveAll(List<ContenidoAudiovisual> items) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (ContenidoAudiovisual c : items) {
                bw.write(factory.toCsv(c));
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al guardar el CSV: " + e.getMessage());
        }
    }
}