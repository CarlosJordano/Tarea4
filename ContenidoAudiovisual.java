package uni1a.model;

import java.util.concurrent.atomic.AtomicInteger;

public abstract class ContenidoAudiovisual {
    private static final AtomicInteger COUNTER = new AtomicInteger(1);
    private final int id;
    private String titulo;
    private int duracionEnMinutos;
    private String genero;

    protected ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero) {
        this.id = COUNTER.getAndIncrement();
        setTitulo(titulo);
        setDuracionEnMinutos(duracionEnMinutos);
        setGenero(genero);
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        this.titulo = titulo;
    }

    public int getDuracionEnMinutos() {
        return duracionEnMinutos;
    }

    public void setDuracionEnMinutos(int duracionEnMinutos) {
        if (duracionEnMinutos <= 0) {
            throw new IllegalArgumentException("La duración debe ser positiva");
        }
        this.duracionEnMinutos = duracionEnMinutos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        if (genero == null || genero.isBlank()) {
            throw new IllegalArgumentException("El género no puede estar vacío");
        }
        this.genero = genero;
    }

    public abstract void mostrarDetalles();
}