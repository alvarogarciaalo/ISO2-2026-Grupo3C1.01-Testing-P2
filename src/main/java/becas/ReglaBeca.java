package becas;

/** Regla de concesión de un tipo de beca (Open/Closed: nuevas becas = nuevas reglas). */
public interface ReglaBeca {
    TipoBeca tipo();

    boolean cumple(Estudiante estudiante);
}
