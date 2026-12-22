package tests;

import clinica.BaseDatos;
import org.testng.annotations.*;
import static org.testng.Assert.assertEquals;

public class BaseDatosTest {
    @BeforeClass
    public void crear() { BaseDatos.crear(); }

    @BeforeMethod
    public void limpiar() { BaseDatos.ejecutar("DELETE FROM citas"); }

    @Test
    public void insertarConsultarActualizarEliminar() {
        BaseDatos.ejecutar("INSERT INTO citas(paciente,especialidad,fecha) VALUES(?,?,?)",
                "Ana Quispe", "Medicina", "2030-01-15");
        assertEquals(BaseDatos.citas().get(0)[1], "Ana Quispe");
        assertEquals(BaseDatos.ejecutar("UPDATE citas SET especialidad=?", "Pediatria"), 1);
        assertEquals(BaseDatos.citas().get(0)[2], "Pediatria");
        assertEquals(BaseDatos.ejecutar("DELETE FROM citas"), 1);
        assertEquals(BaseDatos.citas().size(), 0);
    }
}
