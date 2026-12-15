package becas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Determina las becas que se le pueden ofrecer a un estudiante. Se evalúan TODAS las reglas: si
 * cumple varias, se le ofrecen todas (puede elegir); si no cumple ninguna, la lista está vacía.
 * Las becas se devuelven en el orden de las reglas (el del enunciado).
 */
public class ServicioBecas {
    private final List<ReglaBeca> reglas;

    public ServicioBecas() {
        this(Arrays.asList(Reglas.EXCELENCIA, Reglas.RESIDENCIA, Reglas.FAMILIA_NUMEROSA, Reglas.INCLUSION));
    }

    /** Permite inyectar otras reglas/orden (inversión de dependencias, facilita las pruebas). */
    public ServicioBecas(List<ReglaBeca> reglas) {
        if (reglas == null) {
            throw new IllegalArgumentException("Las reglas no pueden ser nulas");
        }
        this.reglas = reglas;
    }

    /**
     * @return todas las becas cuya regla cumple el estudiante (lista vacía si no cumple ninguna)
     * @throws IllegalArgumentException si el estudiante es nulo
     */
    public List<TipoBeca> becasOfrecidas(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo");
        }
        List<TipoBeca> ofrecidas = new ArrayList<>();
        for (ReglaBeca regla : reglas) {
            if (regla.cumple(estudiante)) {
                ofrecidas.add(regla.tipo());
            }
        }
        return ofrecidas;
    }

    /**
     * Con datos parciales, devuelve la lista final de becas si cada regla ya está decidida (se
     * cumple o no se cumple, sea cual sea el resto de datos) o vacío si todavía hace falta
     * preguntar más. La nota media debe estar ya informada.
     */
    public Optional<List<TipoBeca>> becasOfrecidasAnticipadas(DatosParciales datos) {
        Estudiante peor = datos.completar(false, null);
        Estudiante mejor = datos.completar(true, null);
        List<TipoBeca> ofrecidas = new ArrayList<>();
        for (ReglaBeca regla : reglas) {
            if (regla.cumple(peor)) {
                ofrecidas.add(regla.tipo());
            } else if (regla.cumple(mejor)) {
                return Optional.empty();
            }
        }
        return Optional.of(Collections.unmodifiableList(ofrecidas));
    }

    /**
     * Siguiente dato que conviene preguntar: el primero (de más a menos restrictivo) que todavía
     * puede decidir alguna regla pendiente. Vacío si ya no hace falta preguntar nada.
     */
    public Optional<Campo> siguienteCampo(DatosParciales datos) {
        if (!datos.tiene(Campo.NOTA_MEDIA)) {
            return Optional.of(Campo.NOTA_MEDIA);
        }
        Estudiante peor = datos.completar(false, null);
        Estudiante mejor = datos.completar(true, null);
        for (Campo campo : Campo.values()) {
            if (datos.tiene(campo)) {
                continue;
            }
            Estudiante conPeor = datos.completar(true, campo);
            for (ReglaBeca regla : reglas) {
                boolean pendiente = !regla.cumple(peor) && regla.cumple(mejor);
                if (pendiente && !regla.cumple(conPeor)) {
                    return Optional.of(campo);
                }
            }
        }
        return Optional.empty();
    }
}
