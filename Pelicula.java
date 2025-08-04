package uni1a.model;

public class Pelicula extends ContenidoAudiovisual {
    private String estudio;

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        setEstudio(estudio);
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        if (estudio == null || estudio.isBlank()) {
            throw new IllegalArgumentException("El estudio no puede estar vacío");
        }
        this.estudio = estudio;
    }

    @Override
    public void mostrarDetalles() {
        System.out.printf(
            "[%d] Película: %s (%d min) – Género: %s, Estudio: %s%n",
            getId(), getTitulo(), getDuracionEnMinutos(), getGenero(), getEstudio()
        );
    }
}