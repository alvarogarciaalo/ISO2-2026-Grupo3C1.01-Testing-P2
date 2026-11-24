package becas;

/**
 * Datos que se piden al estudiante, en orden de más a menos restrictivo (de más a menos becas
 * a las que afectan). Cada campo guarda su valor más favorable y más desfavorable para obtener
 * una beca; se usan para saber, con datos parciales, qué becas siguen siendo posibles.
 * Suposición: todas las reglas son monótonas en estos campos (menos renta, más discapacidad,
 * más hermanos y más distancia nunca empeoran la concesión). La nota se pregunta siempre la primera.
 */
public enum Campo {
    NOTA_MEDIA(false, 10.0, 0.0),
    RENTA(false, 0.0, Estudiante.RENTA_MAX),
    DISCAPACIDAD(true, 100.0, 0.0),
    HERMANOS(true, Estudiante.HERMANOS_MAX, 0.0),
    DISTANCIA(false, Estudiante.DISTANCIA_MAX, 0.0);

    private final boolean entero;
    private final double favorable;
    private final double desfavorable;

    Campo(boolean entero, double favorable, double desfavorable) {
        this.entero = entero;
        this.favorable = favorable;
        this.desfavorable = desfavorable;
    }

    public boolean esEntero() { return entero; }
    double favorable() { return favorable; }
    double desfavorable() { return desfavorable; }
}
