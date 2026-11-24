package becas;

/** Tipologías de beca que se pueden ofrecer. */
public enum TipoBeca {
    EXCELENCIA("Beca de Excelencia", "Exención total de tasas + dotación de 1.000 €"),
    RESIDENCIA("Beca de Residencia", "Exención total + ayuda de alojamiento"),
    FAMILIA_NUMEROSA("Beca de Familia Numerosa", "Exención total de tasas"),
    INCLUSION("Beca de Inclusión", "Exención total + dotación de apoyo tecnológico");

    private final String nombre;
    private final String descripcion;

    TipoBeca(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
}
