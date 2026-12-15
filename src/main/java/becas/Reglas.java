package becas;

/** Las cuatro reglas del enunciado, una por beca. */
public final class Reglas {
    private Reglas() { }

    /** Nota >= 8,5 y renta < 30.000 €. */
    public static final ReglaBeca EXCELENCIA = new ReglaBeca() {
        public TipoBeca tipo() { return TipoBeca.EXCELENCIA; }
        public boolean cumple(Estudiante e) {
            return e.getNotaMedia() >= 8.5 && e.getRentaFamiliar() < 30000;
        }
    };

    /**
     * Nota entre 6,5 y 8,4, renta < 20.000 € y distancia > 50 km.
     * Suposición: «8,4» se interpreta como «< 8,5» (la nota media tiene decimales y, si no,
     * un 8,45 no tendría beca alguna aunque quedara entre ambos tramos).
     */
    public static final ReglaBeca RESIDENCIA = new ReglaBeca() {
        public TipoBeca tipo() { return TipoBeca.RESIDENCIA; }
        public boolean cumple(Estudiante e) {
            return e.getNotaMedia() >= 6.5 && e.getNotaMedia() < 8.5
                    && e.getRentaFamiliar() < 20000
                    && e.getDistanciaKm() > 50;
        }
    };

    /** Nota >= 5,0, renta < 15.000 € y 3 o más hermanos. */
    public static final ReglaBeca FAMILIA_NUMEROSA = new ReglaBeca() {
        public TipoBeca tipo() { return TipoBeca.FAMILIA_NUMEROSA; }
        public boolean cumple(Estudiante e) {
            return e.getNotaMedia() >= 5.0 && e.getRentaFamiliar() < 15000 && e.getNumHermanos() >= 3;
        }
    };

    /** Discapacidad >= 33 % y nota >= 5,0. */
    public static final ReglaBeca INCLUSION = new ReglaBeca() {
        public TipoBeca tipo() { return TipoBeca.INCLUSION; }
        public boolean cumple(Estudiante e) {
            return e.getGradoDiscapacidad() >= 33 && e.getNotaMedia() >= 5.0;
        }
    };
}
