package uni1a.model;

public class Documental extends ContenidoAudiovisual {
    private String tema;

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        setTema(tema);
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        if (tema == null || tema.isBlank()) {
            throw new IllegalArgumentException("El tema no puede estar vacío");
        }
        this.tema = tema;
    }

    @Override
    public void mostrarDetalles() {
        System.out.printf(
            "[%d] Documental: %s (%d min) – Género: %s, Tema: %s%n",
            getId(), getTitulo(), getDuracionEnMinutos(), getGenero(), getTema()
        );
    }
}