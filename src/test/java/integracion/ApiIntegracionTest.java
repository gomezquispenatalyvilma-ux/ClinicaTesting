package integracion;

import clinica.App;
import clinica.BaseDatos;
import org.junit.jupiter.api.*;
import java.net.URI;
import java.net.http.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** Integracion: servidor + validador + base de datos, sin navegador. */
class ApiIntegracionTest {
    private final HttpClient cliente = HttpClient.newHttpClient();

    @BeforeAll static void iniciar() throws Exception { App.iniciar(); }
    @AfterAll static void detener() { App.detener(); }
    @BeforeEach void limpiar() { BaseDatos.ejecutar("DELETE FROM citas"); }

    private int post(String cuerpo) throws Exception {
        HttpRequest r = HttpRequest.newBuilder(URI.create("http://localhost:8090/api/citas"))
                .POST(HttpRequest.BodyPublishers.ofString(cuerpo)).build();
        return cliente.send(r, HttpResponse.BodyHandlers.ofString()).statusCode();
    }

    private final String cita = "{\"paciente\":\"Ana Quispe\",\"especialidad\":\"Medicina\",\"fecha\":\"2030-01-15\"}";

    @Test void citaValidaSeGuarda() throws Exception {
        assertEquals(201, post(cita));
        assertEquals(1, BaseDatos.citas().size());
    }

    @Test void citaDuplicadaNoSeGuarda() throws Exception {
        post(cita);
        assertEquals(409, post(cita));
        assertEquals(1, BaseDatos.citas().size());
    }

    @Test void citaInvalidaNoSeGuarda() throws Exception {
        assertEquals(400, post("{}"));
        assertEquals(0, BaseDatos.citas().size());
    }
}
