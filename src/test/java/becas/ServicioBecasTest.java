package becas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional; 
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Implementación en JUnit 5 de los casos de prueba diseñados para el Problema 2 (Becas):
 * Apartado 6 (Each Use), Apartado 8 (Cobertura de decisiones) y Apartado 9 (Cobertura MC/DC).
 */
class ServicioBecasTest {

    private ServicioBecas servicio;

    @BeforeEach
    void prepararServicio() {
        servicio = new ServicioBecas();
    }

    @Nested
    @DisplayName("Apartado 6 · Conjunto Each Use (EU-1 a EU-12 y EX-1 a EX-15)")
    class EachUseTests {

        @DisplayName("Casos válidos EU-1 a EU-12")
        @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, disc={4}, herm={5}")
        @MethodSource("becas.ServicioBecasTest#casosEachUseValidos")
        void evaluaCadaValorValidoDeEachUse(String caso, double nota, double renta, double distancia,
                                            int discapacidad, int hermanos, List<TipoBeca> esperado) {
            Estudiante estudiante = new Estudiante(nota, renta, distancia, discapacidad, hermanos);
            assertEquals(esperado, servicio.becasOfrecidas(estudiante));
        }

        @DisplayName("Entradas inválidas en el constructor EX-1 a EX-14")
        @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, disc={4}, herm={5}")
        @MethodSource("becas.ServicioBecasTest#casosInvalidosConstructor")
        void rechazaEntradasInvalidasEnElConstructor(String caso, double nota, double renta, double distancia,
                                                     int discapacidad, int hermanos) {
            assertThrows(DatosEstudianteInvalidosException.class,
                    () -> new Estudiante(nota, renta, distancia, discapacidad, hermanos));
        }

        @Test
        @DisplayName("EX-15: estudiante nulo lanza IllegalArgumentException")
        void rechazaEstudianteNuloEnElServicio() {
            assertThrows(IllegalArgumentException.class, () -> servicio.becasOfrecidas(null));
        }
    }

    @Nested
    @DisplayName("Apartado 8 · Cobertura de decisiones (DC-1 a DC-12)")
    class CoberturaDecisionesTests {

        @DisplayName("Decisiones válidas DC-1 a DC-6")
        @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, disc={4}, herm={5}")
        @MethodSource("becas.ServicioBecasTest#casosDecisionesValidas")
        void cubreDecisionesValidas(String caso, double nota, double renta, double distancia,
                                    int discapacidad, int hermanos, List<TipoBeca> esperado) {
            Estudiante estudiante = new Estudiante(nota, renta, distancia, discapacidad, hermanos);
            assertEquals(esperado, servicio.becasOfrecidas(estudiante));
        }

        @DisplayName("Decisiones de validación inválidas DC-7 a DC-11")
        @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, disc={4}, herm={5}")
        @MethodSource("becas.ServicioBecasTest#casosDecisionesInvalidas")
        void cubreDecisionesInvalidas(String caso, double nota, double renta, double distancia,
                                      int discapacidad, int hermanos) {
            assertThrows(DatosEstudianteInvalidosException.class,
                    () -> new Estudiante(nota, renta, distancia, discapacidad, hermanos));
        }

        @Test
        @DisplayName("DC-12: estudiante nulo cubre decisión NULO = V")
        void cubreDecisionNulo() {
            assertThrows(IllegalArgumentException.class, () -> servicio.becasOfrecidas(null));
        }
    }

    @Nested
    @DisplayName("Apartado 9 · Cobertura MC/DC consolidada (32 casos)")
    class CoberturaMcdcTests {

        @DisplayName("Casos válidos MC/DC")
        @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, disc={4}, herm={5}")
        @MethodSource("becas.ServicioBecasTest#casosMCDCValidos")
        void cubreCondicionesIndependientesValidas(String caso, double nota, double renta, double distancia,
                                                  int discapacidad, int hermanos, List<TipoBeca> esperado) {
            Estudiante estudiante = new Estudiante(nota, renta, distancia, discapacidad, hermanos);
            assertEquals(esperado, servicio.becasOfrecidas(estudiante));
        }

        @DisplayName("Entradas inválidas MC/DC")
        @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, disc={4}, herm={5}")
        @MethodSource("becas.ServicioBecasTest#casosMCDCInvalidos")
        void cubreCondicionesIndependientesInvalidas(String caso, double nota, double renta, double distancia,
                                                     int discapacidad, int hermanos) {
            assertThrows(DatosEstudianteInvalidosException.class,
                    () -> new Estudiante(nota, renta, distancia, discapacidad, hermanos));
        }

        @Test
        @DisplayName("MX-NULL: estudiante nulo en MC/DC")
        void rechazaEstudianteNuloEnMCDC() {
            assertThrows(IllegalArgumentException.class, () -> servicio.becasOfrecidas(null));
        }
    }

    @Nested
    @DisplayName("Pruebas unitarias adicionales de dominio y servicio")
    class PruebasAdicionalesTests {

        @Test
        @DisplayName("Constructor de ServicioBecas rechaza lista de reglas nula")
        void rechazaReglasNulasAlConstruirElServicio() {
            assertThrows(IllegalArgumentException.class, () -> new ServicioBecas(null));
        }

        @Test
        @DisplayName("Cada TipoBeca expone nombre y descripción no vacíos")
        void exponeNombreYDescripcionEnCadaTipoDeBeca() {
            for (TipoBeca tipo : TipoBeca.values()) {
                assertFalse(tipo.getNombre().isBlank());
                assertFalse(tipo.getDescripcion().isBlank());
            }
        }
    }

    static Stream<Arguments> casosEachUseValidos() {
        return Stream.of(
                Arguments.of("EU-1", 0.0, 15000.0, 50.0, 15, 0, Collections.emptyList()),
                Arguments.of("EU-2", 3.0, 29999.99, 25.0, 32, 30, Collections.emptyList()),
                Arguments.of("EU-3", 4.99, 10000.0, 0.0, 33, 10, Collections.emptyList()),
                Arguments.of("EU-4", 5.0, 20000.0, 20000.0, 60, 3, List.of(TipoBeca.INCLUSION)),
                Arguments.of("EU-5", 6.0, 10000000.0, 100.0, 100, 2, List.of(TipoBeca.INCLUSION)),
                Arguments.of("EU-6", 6.49, 17500.0, 50.01, 0, 1, Collections.emptyList()),
                Arguments.of("EU-7", 6.5, 30000.0, 50.0, 15, 0, Collections.emptyList()),
                Arguments.of("EU-8", 7.5, 14999.99, 25.0, 32, 30, List.of(TipoBeca.FAMILIA_NUMEROSA)),
                Arguments.of("EU-9", 8.49, 25000.0, 0.0, 33, 10, List.of(TipoBeca.INCLUSION)),
                Arguments.of("EU-10", 8.5, 0.0, 20000.0, 60, 3,
                        Arrays.asList(TipoBeca.EXCELENCIA, TipoBeca.FAMILIA_NUMEROSA, TipoBeca.INCLUSION)),
                Arguments.of("EU-11", 9.5, 19999.99, 100.0, 100, 2,
                        Arrays.asList(TipoBeca.EXCELENCIA, TipoBeca.INCLUSION)),
                Arguments.of("EU-12", 10.0, 50000.0, 50.01, 0, 1, Collections.emptyList())
        );
    }

    static Stream<Arguments> casosInvalidosConstructor() {
        return Stream.of(
                Arguments.of("EX-1", -0.01, 17500.0, 25.0, 15, 1),
                Arguments.of("EX-2", 10.01, 17500.0, 25.0, 15, 1),
                Arguments.of("EX-3", Double.NaN, 17500.0, 25.0, 15, 1),
                Arguments.of("EX-4", Double.POSITIVE_INFINITY, 17500.0, 25.0, 15, 1),
                Arguments.of("EX-5", 7.5, -0.01, 25.0, 15, 1),
                Arguments.of("EX-6", 7.5, 10000000.01, 25.0, 15, 1),
                Arguments.of("EX-7", 7.5, Double.NaN, 25.0, 15, 1),
                Arguments.of("EX-8", 7.5, 17500.0, -0.01, 15, 1),
                Arguments.of("EX-9", 7.5, 17500.0, 20000.01, 15, 1),
                Arguments.of("EX-10", 7.5, 17500.0, Double.NaN, 15, 1),
                Arguments.of("EX-11", 7.5, 17500.0, 25.0, -1, 1),
                Arguments.of("EX-12", 7.5, 17500.0, 25.0, 101, 1),
                Arguments.of("EX-13", 7.5, 17500.0, 25.0, 15, -1),
                Arguments.of("EX-14", 7.5, 17500.0, 25.0, 15, 31)
        );
    }

    static Stream<Arguments> casosDecisionesValidas() {
        return Stream.of(
                Arguments.of("DC-1", 3.0, 50000.0, 0.0, 0, 0, Collections.emptyList()),
                Arguments.of("DC-2", 9.5, 25000.0, 0.0, 0, 0, List.of(TipoBeca.EXCELENCIA)),
                Arguments.of("DC-3", 7.5, 17500.0, 100.0, 0, 0, List.of(TipoBeca.RESIDENCIA)),
                Arguments.of("DC-4", 6.0, 10000.0, 0.0, 0, 3, List.of(TipoBeca.FAMILIA_NUMEROSA)),
                Arguments.of("DC-5", 5.0, 50000.0, 0.0, 33, 0, List.of(TipoBeca.INCLUSION)),
                Arguments.of("DC-6", 9.5, 10000.0, 100.0, 60, 10,
                        Arrays.asList(TipoBeca.EXCELENCIA, TipoBeca.FAMILIA_NUMEROSA, TipoBeca.INCLUSION))
        );
    }

    static Stream<Arguments> casosDecisionesInvalidas() {
        return Stream.of(
                Arguments.of("DC-7", Double.NaN, 17500.0, 25.0, 15, 1),
                Arguments.of("DC-8", 7.5, -0.01, 25.0, 15, 1),
                Arguments.of("DC-9", 7.5, 17500.0, 20000.01, 15, 1),
                Arguments.of("DC-10", 7.5, 17500.0, 25.0, -1, 1),
                Arguments.of("DC-11", 7.5, 17500.0, 25.0, 15, 31)
        );
    }

    static Stream<Arguments> casosMCDCValidos() {
        return Stream.of(
                Arguments.of("MN-1", 7.5, 17500.0, 25.0, 15, 1, Collections.emptyList()),
                Arguments.of("ME-1", 9.5, 25000.0, 0.0, 0, 0, List.of(TipoBeca.EXCELENCIA)),
                Arguments.of("ME-2", 9.5, 30000.0, 0.0, 0, 0, Collections.emptyList()),
                Arguments.of("ME-3", 8.49, 25000.0, 0.0, 0, 0, Collections.emptyList()),
                Arguments.of("MS-1", 7.5, 17500.0, 100.0, 0, 0, List.of(TipoBeca.RESIDENCIA)),
                Arguments.of("MS-2", 6.49, 17500.0, 100.0, 0, 0, Collections.emptyList()),
                Arguments.of("MS-3", 8.5, 17500.0, 100.0, 0, 0, List.of(TipoBeca.EXCELENCIA)),
                Arguments.of("MS-4", 7.5, 20000.0, 100.0, 0, 0, Collections.emptyList()),
                Arguments.of("MS-5", 7.5, 17500.0, 50.0, 0, 0, Collections.emptyList()),
                Arguments.of("MF-1", 6.0, 10000.0, 0.0, 0, 3, List.of(TipoBeca.FAMILIA_NUMEROSA)),
                Arguments.of("MF-2", 4.99, 10000.0, 0.0, 0, 3, Collections.emptyList()),
                Arguments.of("MF-3", 6.0, 15000.0, 0.0, 0, 3, Collections.emptyList()),
                Arguments.of("MF-4", 6.0, 10000.0, 0.0, 0, 2, Collections.emptyList()),
                Arguments.of("MI-1", 5.0, 50000.0, 0.0, 33, 0, List.of(TipoBeca.INCLUSION)),
                Arguments.of("MI-2", 4.99, 50000.0, 0.0, 33, 0, Collections.emptyList()),
                Arguments.of("MI-3", 5.0, 50000.0, 0.0, 32, 0, Collections.emptyList()),
                Arguments.of("DC-1", 3.0, 50000.0, 0.0, 0, 0, Collections.emptyList()),
                Arguments.of("DC-6", 9.5, 10000.0, 100.0, 60, 10,
                        Arrays.asList(TipoBeca.EXCELENCIA, TipoBeca.FAMILIA_NUMEROSA, TipoBeca.INCLUSION))
        );
    }

    static Stream<Arguments> casosMCDCInvalidos() {
        return Stream.of(
                Arguments.of("MN-2", Double.NaN, 17500.0, 25.0, 15, 1),
                Arguments.of("MN-3", -0.01, 17500.0, 25.0, 15, 1),
                Arguments.of("MN-4", 10.01, 17500.0, 25.0, 15, 1),
                Arguments.of("MR-2", 7.5, Double.NaN, 25.0, 15, 1),
                Arguments.of("MR-3", 7.5, -0.01, 25.0, 15, 1),
                Arguments.of("MR-4", 7.5, 10000000.01, 25.0, 15, 1),
                Arguments.of("MD-2", 7.5, 17500.0, Double.NaN, 15, 1),
                Arguments.of("MD-3", 7.5, 17500.0, -0.01, 15, 1),
                Arguments.of("MD-4", 7.5, 17500.0, 20000.01, 15, 1),
                Arguments.of("MC-2", 7.5, 17500.0, 25.0, -1, 1),
                Arguments.of("MC-3", 7.5, 17500.0, 25.0, 101, 1),
                Arguments.of("MH-2", 7.5, 17500.0, 25.0, 15, -1),
                Arguments.of("MH-3", 7.5, 17500.0, 25.0, 15, 31)
        );
    }
@Test
        @DisplayName("DatosParciales y Campo gestionan valores parciales y validaciones")
        void pruebaDatosParcialesYCampo() {
            DatosParciales vacio = new DatosParciales();
            assertFalse(vacio.tiene(Campo.NOTA_MEDIA));
            assertThrows(IllegalStateException.class, () -> vacio.valor(Campo.NOTA_MEDIA));

            DatosParciales conNota = vacio.con(Campo.NOTA_MEDIA, 9.0);
            assertEquals(9.0, conNota.valor(Campo.NOTA_MEDIA));
            assertThrows(DatosEstudianteInvalidosException.class, () -> vacio.con(Campo.NOTA_MEDIA, 12.0));
        }

        @Test
        @DisplayName("Evaluación anticipada y siguiente campo en ServicioBecas")
        void pruebaEvaluacionAnticipadaYSiguienteCampo() {
            DatosParciales datos = new DatosParciales();
            assertEquals(Optional.of(Campo.NOTA_MEDIA), servicio.siguienteCampo(datos));

            // Con nota 2.0 no puede obtener ninguna beca; se decide sin pedir más datos
            datos = datos.con(Campo.NOTA_MEDIA, 2.0);
            assertEquals(Optional.empty(), servicio.siguienteCampo(datos));
            assertEquals(Optional.of(Collections.emptyList()), servicio.becasOfrecidasAnticipadas(datos));

            // Con nota 9.0 aún depende de renta, discapacidad, hermanos o distancia
            DatosParciales notaAlta = new DatosParciales().con(Campo.NOTA_MEDIA, 9.0);
            assertEquals(Optional.of(Campo.RENTA), servicio.siguienteCampo(notaAlta));
            assertEquals(Optional.empty(), servicio.becasOfrecidasAnticipadas(notaAlta));
        }

        @Test
        @DisplayName("Main ejecuta el flujo completo por consola")
        void pruebaFlujoMainPorConsola() {
            java.io.InputStream entradaOriginal = System.in;
            try {
                // Simula entradas inválidas y luego datos válidos que deciden la beca
                String simulacion = "abc\n15\n9,0\n10000\n0\n0\n";
                System.setIn(new java.io.ByteArrayInputStream(simulacion.getBytes()));
                Main.main(new String[0]);

                // Simula fin de entrada prematuro
                System.setIn(new java.io.ByteArrayInputStream(new byte[0]));
                Main.main(new String[0]);
            } finally {
                System.setIn(entradaOriginal);
            }
        
        }
    }