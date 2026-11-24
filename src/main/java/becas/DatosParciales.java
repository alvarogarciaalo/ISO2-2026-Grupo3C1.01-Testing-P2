package becas;

import java.util.EnumMap;

/** Datos del estudiante conocidos hasta ahora (inmutable: cada respuesta crea un objeto nuevo). */
public final class DatosParciales {
    private final EnumMap<Campo, Double> valores;

    public DatosParciales() {
        this.valores = new EnumMap<>(Campo.class);
    }

    private DatosParciales(EnumMap<Campo, Double> valores) {
        this.valores = valores;
    }

    public boolean tiene(Campo campo) {
        return valores.containsKey(campo);
    }

    public double valor(Campo campo) {
        Double v = valores.get(campo);
        if (v == null) {
            throw new IllegalStateException("Dato todavía no conocido: " + campo);
        }
        return v;
    }

    /**
     * Devuelve unos datos nuevos con el valor añadido.
     * @throws DatosEstudianteInvalidosException si el valor está fuera de su dominio
     */
    public DatosParciales con(Campo campo, double valor) {
        EnumMap<Campo, Double> copia = new EnumMap<>(valores);
        copia.put(campo, valor);
        DatosParciales nuevos = new DatosParciales(copia);
        nuevos.completar(true, null); // valida los datos ya conocidos
        return nuevos;
    }

    /**
     * Completa los datos desconocidos con su valor más favorable ({@code favorable = true}) o más
     * desfavorable. {@code forzadoAlPeor} fuerza ese campo al valor desfavorable (puede ser null).
     */
    Estudiante completar(boolean favorable, Campo forzadoAlPeor) {
        double nota = tiene(Campo.NOTA_MEDIA) ? valor(Campo.NOTA_MEDIA) : 5.0;
        return new Estudiante(
                nota,
                dato(Campo.RENTA, favorable, forzadoAlPeor),
                dato(Campo.DISTANCIA, favorable, forzadoAlPeor),
                (int) dato(Campo.DISCAPACIDAD, favorable, forzadoAlPeor),
                (int) dato(Campo.HERMANOS, favorable, forzadoAlPeor));
    }

    private double dato(Campo campo, boolean favorable, Campo forzadoAlPeor) {
        if (campo == forzadoAlPeor) {
            return campo.desfavorable();
        }
        if (tiene(campo)) {
            return valor(campo);
        }
        return favorable ? campo.favorable() : campo.desfavorable();
    }
}
