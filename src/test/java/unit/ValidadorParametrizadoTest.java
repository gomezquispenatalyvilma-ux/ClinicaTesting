package unit;

import clinica.Validador;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ValidadorParametrizadoTest {
    private String manana;

    @BeforeEach
    void preparar() {
        manana = LocalDate.now().plusDays(1).toString();
    }

    @DisplayName("Todas las especialidades son validas")
    @ParameterizedTest
    @ValueSource(strings = {"Medicina", "Odontologia", "Pediatria"})
    void especialidades(String especialidad) {
        assertEquals("", Validador.validar("Ana Quispe", especialidad, manana));
    }

    @DisplayName("Valores limite: nombres de menos de 3 letras")
    @ParameterizedTest
    @ValueSource(strings = {"", "A", "An", "   "})
    void nombresInvalidos(String nombre) {
        assertEquals("Nombre de paciente invalido", Validador.validar(nombre, "Medicina", manana));
    }
}
