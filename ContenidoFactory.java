package uni1a.repository;

import uni1a.model.*;

public class ContenidoFactory {
    public ContenidoAudiovisual fromCsv(String csvLine) {
        String[] cols = csvLine.split(";");
        switch (cols[0]) {
            case "P": 
                return new Pelicula(cols[1], Integer.parseInt(cols[2]), cols[3], cols[4]);
            case "S": 
                return new SerieDeTV(cols[1], Integer.parseInt(cols[2]), cols[3], Integer.parseInt(cols[4]));
            case "D": 
                return new Documental(cols[1], Integer.parseInt(cols[2]), cols[3], cols[4]);
            default:
                throw new IllegalArgumentException("Tipo desconocido: " + cols[0]);
        }
    }

    public String toCsv(ContenidoAudiovisual c) {
        if (c instanceof Pelicula p) {
            return String.join(";", "P", p.getTitulo(), String.valueOf(p.getDuracionEnMinutos()),
                                 p.getGenero(), p.getEstudio());
        }
        if (c instanceof SerieDeTV s) {
            return String.join(";", "S", s.getTitulo(), String.valueOf(s.getDuracionEnMinutos()),
                                 s.getGenero(), String.valueOf(s.getTemporadas()));
        }
        if (c instanceof Documental d) {
            return String.join(";", "D", d.getTitulo(), String.valueOf(d.getDuracionEnMinutos()),
                                 d.getGenero(), d.getTema());
        }
        throw new IllegalArgumentException("No se puede serializar: " + c.getClass());
    }
}