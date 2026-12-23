package tests;

import clinica.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import pages.*;
import static org.testng.Assert.assertEquals;

/** Guia 14: un solo navegador, pasos que dependen del anterior y SoftAssert. */
public class FlujoTest {
    private WebDriver driver;
    private ClinicaPage login;
    private CitasPage citas;

    @BeforeClass
    public void iniciar() throws Exception {
        App.iniciar();
        BaseDatos.ejecutar("DELETE FROM citas");
        driver = new ChromeDriver();
        login = new ClinicaPage(driver);
        citas = new CitasPage(driver);
    }

    @AfterClass(alwaysRun = true)
    public void cerrar() {
        if (driver != null) driver.quit();
        App.detener();
    }

    @Test
    public void paso1Ingresar() {
        login.abrir();
        assertEquals(login.login("admin", "1234"), "Bienvenido");
    }

    @Test(dependsOnMethods = "paso1Ingresar")
    public void paso2Reservar() {
        citas.reservarConEnter("Pedro Ticona", "2030-08-01");
        citas.esperarMensaje("Cita registrada");
        SoftAssert suave = new SoftAssert();
        suave.assertEquals(BaseDatos.citas().size(), 1);
        suave.assertEquals(BaseDatos.citas().get(0)[1], "Pedro Ticona");
        suave.assertAll();
    }

    @Test(dependsOnMethods = "paso2Reservar")
    public void paso3Eliminar() {
        citas.eliminar("Pedro Ticona", true);
        citas.esperarMensaje("Cita eliminada");
        assertEquals(BaseDatos.citas().size(), 0);
    }
}
