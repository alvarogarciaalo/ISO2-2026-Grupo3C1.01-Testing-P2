package becas;

/**
 * Datos de un estudiante relevantes para la beca. Inmutable: valida en el constructor
 * (encapsulamiento), de modo que la lógica de becas siempre trabaja con datos válidos.
 */
public final class Estudiante {
    public static final double NOTA_MIN = 0.0;
    public static final double NOTA_MAX = 10.0;
    public static final int DISCAPACIDAD_MIN = 0;
    public static final int DISCAPACIDAD_MAX = 100;
    /** Topes razonables para descartar valores absurdos o exagerados. */
    public static final double RENTA_MAX = 10_000_000.0;
    public static final double DISTANCIA_MAX = 20_000.0;
    public static final int HERMANOS_MAX = 30;

    private final double notaMedia;
    private final double rentaFamiliar;
    private final double distanciaKm;
    private final int gradoDiscapacidad;
    private final int numHermanos;

    /**
     * @param notaMedia         entre 0 y 10 (ambos incluidos)
     * @param rentaFamiliar     en euros, entre 0 y 10.000.000
     * @param distanciaKm       distancia domicilio-campus en km, entre 0 y 20.000
     * @param gradoDiscapacidad porcentaje entre 0 y 100
     * @param numHermanos       entre 0 y 30
     * @throws DatosEstudianteInvalidosException si algún dato está fuera de rango
     */
    public Estudiante(double notaMedia, double rentaFamiliar, double distanciaKm,
                      int gradoDiscapacidad, int numHermanos) {
        if (!Double.isFinite(notaMedia) || notaMedia < NOTA_MIN || notaMedia > NOTA_MAX) {
            throw new DatosEstudianteInvalidosException("La nota media debe estar entre 0 y 10: " + notaMedia);
        }
        if (!Double.isFinite(rentaFamiliar) || rentaFamiliar < 0 || rentaFamiliar > RENTA_MAX) {
            throw new DatosEstudianteInvalidosException("La renta familiar debe estar entre 0 y 10.000.000 €: " + texto(rentaFamiliar));
        }
        if (!Double.isFinite(distanciaKm) || distanciaKm < 0 || distanciaKm > DISTANCIA_MAX) {
            throw new DatosEstudianteInvalidosException("La distancia debe estar entre 0 y 20.000 km: " + texto(distanciaKm));
        }
        if (gradoDiscapacidad < DISCAPACIDAD_MIN || gradoDiscapacidad > DISCAPACIDAD_MAX) {
            throw new DatosEstudianteInvalidosException("El grado de discapacidad debe estar entre 0 y 100: " + gradoDiscapacidad);
        }
        if (numHermanos < 0 || numHermanos > HERMANOS_MAX) {
            throw new DatosEstudianteInvalidosException("El número de hermanos debe estar entre 0 y 30: " + numHermanos);
        }
        this.notaMedia = notaMedia;
        this.rentaFamiliar = rentaFamiliar;
        this.distanciaKm = distanciaKm;
        this.gradoDiscapacidad = gradoDiscapacidad;
        this.numHermanos = numHermanos;
    }

    private static String texto(double valor) {
        return Double.isFinite(valor) ? java.math.BigDecimal.valueOf(valor).toPlainString() : String.valueOf(valor);
    }

    public double getNotaMedia() { return notaMedia; }
    public double getRentaFamiliar() { return rentaFamiliar; }
    public double getDistanciaKm() { return distanciaKm; }
    public int getGradoDiscapacidad() { return gradoDiscapacidad; }
    public int getNumHermanos() { return numHermanos; }
}
