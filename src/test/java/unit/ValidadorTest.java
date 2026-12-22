package unit;

import clinica.Validador;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ValidadorTest {
    private final String manana = LocalDate.now().plusDays(1).toString();

    @Test void citaValida() {
        assertEquals("", Validador.validar("Ana Quispe", "Medicina", manana));
    }
    @Test void nombreCorto() {
        assertEquals("Nombre de paciente invalido", Validador.validar("An", "Medicina", manana));
    }
    @Test void especialidadInexistente() {
        assertEquals("Especialidad invalida", Validador.validar("Ana Quispe", "Magia", manana));
    }
    @Test void fechaPasada() {
        assertEquals("La fecha ya paso", Validador.validar("Ana Quispe", "Medicina", "2020-01-01"));
    }
    @Test void fechaMalEscrita() {
        assertEquals("Fecha invalida", Validador.validar("Ana Quispe", "Medicina", "mañana"));
    }
}
