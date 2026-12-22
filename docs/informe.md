# Informe: Automatización de pruebas - Sistema de citas Clínica San Román

**Objetivo:** verificar el login y la reserva de citas con pruebas unitarias, de API, de interfaz y de base de datos.

**Herramientas:** IntelliJ IDEA, Maven, JUnit 5, TestNG, Selenium WebDriver e IDE (POM), Postman, Newman, H2.

| ID | Caso | Resultado esperado | Herramienta |
|----|------|--------------------|-------------|
| CP01 | Login correcto | Bienvenido / 200 | WebDriver, Postman, IDE |
| CP02 | Login incorrecto | Credenciales incorrectas / 401 | WebDriver, Postman |
| CP03 | Reserva válida | Cita registrada y 1 fila en BD | WebDriver + BD |
| CP04 | Nombre corto | Rechazada, 0 filas | JUnit, WebDriver |
| CP05 | Fecha pasada | Rechazada, 0 filas | JUnit, WebDriver |
| CP06 | Especialidad o fecha inválida | Mensaje de error | JUnit |
| CP07 | Horario ocupado | Horario ocupado / 409 | WebDriver, Postman |
| CP08 | Listar y eliminar cita | 200 | Postman |

## Evidencias (pega tus capturas)
1. JUnit  2. TestNG  3. Postman  4. Reporte Newman  5. Selenium IDE

## Conclusiones
(Escríbelas con tus palabras después de ejecutar las pruebas.)
