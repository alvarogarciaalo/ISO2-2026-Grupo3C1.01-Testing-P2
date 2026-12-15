package becas;

/** Se lanza cuando algún dato del estudiante está fuera de su dominio válido. */
public class DatosEstudianteInvalidosException extends IllegalArgumentException {
    public DatosEstudianteInvalidosException(String mensaje) {
        super(mensaje);
    }
}
