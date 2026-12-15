package becas;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Interfaz mínima por línea de comandos (desacoplada de la lógica de dominio). Pregunta los datos
 * de más a menos restrictivo, vuelve a pedir un dato si no es válido y se detiene en cuanto cada
 * beca queda decidida (se cumple o no). Ofrece todas las becas que cumple el estudiante.
 */
public class Main {
    private static final String NUMERO_DECIMAL = "\\d+([.,]\\d+)?";
    private static final String NUMERO_ENTERO = "\\d+";

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ServicioBecas servicio = new ServicioBecas();
        DatosParciales datos = new DatosParciales();
        try {
            Optional<Campo> campo = servicio.siguienteCampo(datos);
            while (campo.isPresent()) {
                datos = pedirDato(in, datos, campo.get());
                Optional<List<TipoBeca>> resultado = servicio.becasOfrecidasAnticipadas(datos);
                if (resultado.isPresent()) {
                    mostrar(resultado.get());
                    return;
                }
                campo = servicio.siguienteCampo(datos);
            }
            // Solo se llega aquí si no hay nada más que preguntar y no hay resultado anticipado.
            System.out.println("No se han podido determinar las becas.");
        } catch (FinDeEntradaException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void mostrar(List<TipoBeca> becas) {
        if (becas.isEmpty()) {
            System.out.println("Sin beca: no cumple los requisitos de ninguna beca.");
            return;
        }
        System.out.println(becas.size() == 1 ? "Beca que se le puede ofrecer:" : "Becas que se le pueden ofrecer:");
        for (TipoBeca beca : becas) {
            System.out.println(" - " + beca.getNombre() + ": " + beca.getDescripcion());
        }
    }

    /** Pide el dato hasta que tenga formato correcto y entre en los márgenes permitidos. */
    private static DatosParciales pedirDato(Scanner in, DatosParciales datos, Campo campo) {
        while (true) {
            try {
                return datos.con(campo, leer(in, campo));
            } catch (EntradaInvalidaException e) {
                System.out.println(e.getMessage() + " Inténtelo de nuevo.");
            } catch (DatosEstudianteInvalidosException e) {
                System.out.println("Dato no válido: " + e.getMessage() + ". Inténtelo de nuevo.");
            }
        }
    }

    private static String pregunta(Campo campo) {
        switch (campo) {
            case NOTA_MEDIA: return "Nota media (0-10): ";
            case RENTA: return "Renta familiar (€): ";
            case DISCAPACIDAD: return "Grado de discapacidad (%): ";
            case HERMANOS: return "Número de hermanos: ";
            default: return "Distancia al campus (km): ";
        }
    }

    private static double leer(Scanner in, Campo campo) {
        System.out.print(pregunta(campo));
        if (!in.hasNextLine()) {
            throw new FinDeEntradaException("No hay más datos de entrada.");
        }
        String texto = in.nextLine().trim();
        boolean valido = campo.esEntero()
                ? texto.matches(NUMERO_ENTERO) && texto.length() <= 9
                : texto.matches(NUMERO_DECIMAL);
        if (!valido) {
            throw new EntradaInvalidaException("Valor no válido: «" + texto + "» (use solo números"
                    + (campo.esEntero() ? " enteros" : ", p. ej. 7,5") + ").");
        }
        return Double.parseDouble(texto.replace(',', '.'));
    }

    /** Se acabó la entrada antes de tener todos los datos. */
    private static class FinDeEntradaException extends RuntimeException {
        FinDeEntradaException(String mensaje) {
            super(mensaje);
        }
    }

    /** Formato de dato incorrecto (se vuelve a pedir). */
    private static class EntradaInvalidaException extends RuntimeException {
        EntradaInvalidaException(String mensaje) {
            super(mensaje);
        }
    }
}
