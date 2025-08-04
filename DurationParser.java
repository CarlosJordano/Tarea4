package uni1a.util;

public class DurationParser {
    /**
     * Convierte una cadena HH:MM en minutos totales.
     * @throws IllegalArgumentException si el formato o rango es inválido.
     */
    public static int parse(String input) {
        if (!input.matches("\\d{1,2}:\\d{2}")) {
            throw new IllegalArgumentException("Formato no coincide (usa HH:MM).");
        }
        String[] parts = input.split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);
        if (minutes < 0 || minutes >= 60) {
            throw new IllegalArgumentException("Minutos fuera de rango 0–59.");
        }
        return hours * 60 + minutes;
    }
}