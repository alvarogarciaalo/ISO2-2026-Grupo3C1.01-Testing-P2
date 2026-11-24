# ISO2-2026-Grupo3C1.01-Testing-P2

Problema 2: **becas**. Grupo **3C1.01**, curso 2026/27.

Base del segundo trabajo teórico y de las prácticas de testing. **Paso 1 (implementación del programa) hecho por la Pareja 2**; el diseño de casos de prueba y los tests JUnit están pendientes.

## Implementación (Paso 1)

Programa que determina qué becas se le pueden ofrecer a un estudiante según su nota media, renta familiar, distancia al campus, grado de discapacidad y número de hermanos.

| Clase | Responsabilidad |
| --- | --- |
| `Estudiante` | Datos del estudiante: inmutable y validado en el constructor (lanza `DatosEstudianteInvalidosException`). |
| `TipoBeca` | Las cuatro becas: Excelencia, Residencia, Familia Numerosa e Inclusión. |
| `ReglaBeca` / `Reglas` | Una regla por beca, con los umbrales del enunciado. |
| `ServicioBecas` | `becasOfrecidas(Estudiante)` evalúa todas las reglas y devuelve todas las becas que cumple (lista vacía = sin beca). |
| `Campo` / `DatosParciales` | Datos que se van conociendo en la consola; permiten preguntar solo lo necesario sin cambiar el resultado. |
| `Main` | Interfaz por línea de comandos, separada de la lógica de dominio. |

Ejecución: `mvn compile` y `java -cp target/classes becas.Main`.

### Suposiciones (para el diseño de casos de prueba)

- **Se ofrecen todas las becas que cumple el estudiante.** El enunciado habla de la beca que se le puede «ofrecer»: no hay prioridades entre becas y, si cumple varias, elige.
- **Residencia:** «nota entre 6,5 y 8,4» se interpreta como 6,5 ≤ nota < 8,5, para que una nota como 8,45 no quede sin cubrir.
- Todas las becas exigen nota media ≥ 5: con menos, no se ofrece ninguna.
- **Márgenes válidos** (fuera de ellos se lanza `DatosEstudianteInvalidosException`, y la consola vuelve a pedir el dato): nota 0–10, renta 0–10.000.000 €, distancia 0–20.000 km, discapacidad 0–100 %, hermanos 0–30. Los topes de renta, distancia y hermanos son decisión del equipo para descartar valores absurdos.
- La consola pregunta de más a menos restrictivo (nota, renta, discapacidad, hermanos, distancia) y se detiene en cuanto cada beca queda decidida.

## Requisitos

- JDK 21.
- Maven 3.9 o posterior.

## Estructura

```text
pom.xml
README.md
DECISIONS.md
.gitignore
docs/
    enunciado.pdf
    README.md
src/
    main/java/becas/
    test/java/becas/
```

Los archivos `.gitkeep` conservan las carpetas vacías en Git. Las futuras clases deben usar paquetes con nombre, agrupados por responsabilidad.

## Compilación e informes

```shell
mvn clean verify
mvn site
```

- Surefire ejecutará las pruebas JUnit Jupiter de `src/test/java`.
- JaCoCo generará el informe en `target/site/jacoco/index.html` cuando haya clases compiladas y datos de ejecución.
- El mínimo configurado es el **80 % de cobertura de líneas**; un incumplimiento medido hará fallar `verify`.
- Maven Site generará `target/site/index.html`; el informe HTML de pruebas será `target/site/surefire.html` cuando existan pruebas.
- Esta base no contiene código Java ni tests. Por tanto, todavía no hay porcentaje de cobertura que acreditar; Maven y JaCoCo pueden omitir los informes sin datos.

## Organización del trabajo

| Paso | Pareja responsable | Componentes |
| --- | --- | --- |
| Implementación del programa | Pareja 2 | Miguel Ángel Molina Soto e Iván Mozos Cabañas |
| Diseño de casos de prueba | Pareja 3 | Rodrigo Nieto de la Mata y Javier Sánchez-Bermejo Raez |
| Implementación de pruebas JUnit | Pareja 1 | Álvaro García Alonso y Carlos González Navarro |

Usar una rama específica para el programa (por ejemplo, `develop`) y una rama `hotfix` en la fase de implementación de pruebas, conforme al enunciado. Identificar a la pareja responsable de cada paso.

## Documentación

- [Enunciado](docs/enunciado.pdf).
- [Entregables pendientes](docs/README.md).
- [Decisiones](DECISIONS.md).
- [Repositorio principal del equipo](https://github.com/ivanmc28/ISO26-ISO2-3C1.01).

La sección «Parte Testing» de la wiki del repositorio principal ya enlaza este repositorio. Pendiente: compartir el repositorio con todo el equipo y con el profesor de prácticas, y enlazar las wikis de cada pareja.
