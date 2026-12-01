package utilitario;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Fechas {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static String formatear(LocalDate f) { return f == null ? "" : f.format(FMT); }

    /** Convierte "dd/MM/yyyy" en LocalDate; lanza IllegalArgumentException con mensaje claro. */
    public static LocalDate parsear(String texto, String campo) {
        try {
            return LocalDate.parse(texto.trim(), FMT);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("La fecha de \"" + campo + "\" no es válida. Use el formato dd/MM/aaaa.");
        }
    }
}
