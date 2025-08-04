package uni1a.model;

public class SerieDeTV extends ContenidoAudiovisual {
    private int temporadas;

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero, int temporadas) {
        super(titulo, duracionEnMinutos, genero);
        setTemporadas(temporadas);
    }

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        if (temporadas < 1) {
            throw new IllegalArgumentException("Debe haber al menos 1 temporada");
        }
        this.temporadas = temporadas;
    }

    @Override
    public void mostrarDetalles() {
        System.out.printf(
            "[%d] Serie de TV: %s (%d min) – Género: %s, Temporadas: %d%n",
            getId(), getTitulo(), getDuracionEnMinutos(), getGenero(), getTemporadas()
        );
    }
}