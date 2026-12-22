# Plan de pruebas - Citas Clínica San Román

## Fundamentos
Se automatiza lo repetitivo y crítico (login, reserva, eliminación). Pirámide: muchas unitarias, algunas de integración, pocas de interfaz.
Ciclo: análisis, diseño, automatización, ejecución, reporte y mantenimiento.

## Diseño de pruebas unitarias (Validador)
| Entrada | Clase válida | Clases inválidas / límite |
|---|---|---|
| Paciente | 3 o más letras | vacío, 1, 2 letras, espacios |
| Especialidad | las 3 de la lista | otra |
| Fecha | hoy o futura | pasada, mal escrita |

## Diseño de pruebas de integración (API + validador + BD)
| Caso | Esperado |
|---|---|
| Cita válida | 201 y 1 fila |
| Cita repetida | 409 y 1 fila |
| Cita vacía | 400 y 0 filas |

## Temas del curso y dónde se ven
| Tema | Archivo |
|---|---|
| Unitarias JUnit | unit/ |
| Integración | integracion/ApiIntegracionTest, postman/ |
| Funcionales: IDE y GitHub | selenium-ide/, .github/workflows/ |
| WebDriver, elementos e interacciones | tests/AvanzadoTest, pages/CitasPage |
| Localizadores | CitasPage (CSS, XPath, name, id) |
| Esperas | BasePage (explícita, fluida), AvanzadoTest (implícita) |
| Excepciones | BasePage.existe, grupo "excepciones" |
| Patrones | Page Object (pages/), herencia de BasePage |
| Ciclo de vida TestNG | anotaciones Before/After, grupos, prioridad, listener Capturas, testng.xml |
| Base de datos | tests/BaseDatosTest, ClinicaTest |
