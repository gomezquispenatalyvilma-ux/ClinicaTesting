package tests;

import clinica.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.*;
import pages.*;
import java.time.Duration;
import static org.testng.Assert.*;

public class AvanzadoTest {
    WebDriver driver;
    private CitasPage citas;

    @BeforeClass
    public void iniciarApp() throws Exception { App.iniciar(); }

    @AfterClass(alwaysRun = true)
    public void detenerApp() { App.detener(); }

    @BeforeMethod(alwaysRun = true)
    public void abrir() {
        BaseDatos.ejecutar("DELETE FROM citas");
        BaseDatos.ejecutar("INSERT INTO citas(paciente,especialidad,fecha) VALUES(?,?,?)",
                "Rosa Condori", "Pediatria", "2030-05-10");
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
        ClinicaPage login = new ClinicaPage(driver);
        login.abrir();
        login.login("admin", "1234");
        citas = new CitasPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void cerrar() {
        if (driver != null) driver.quit();
    }

    @Test(groups = "interacciones", priority = 1)
    public void checkboxRadioYHover() {
        assertTrue(citas.marcarPrimeraVez());
        assertTrue(citas.elegirTarde());
        assertTrue(citas.verAyuda().startsWith("Formato"));
    }

    @Test(groups = "interacciones", priority = 2)
    public void reservarConTeclado() {
        citas.reservarConEnter("Juan Apaza", "2030-06-01");
        citas.esperarMensaje("Cita registrada");
        assertTrue(citas.filaDe("Juan Apaza").isDisplayed());
    }

    @Test(groups = "alertas", priority = 3)
    public void cancelarEliminacion() {
        citas.eliminar("Rosa Condori", false);
        assertEquals(BaseDatos.citas().size(), 1);
    }

    @Test(groups = "alertas", priority = 4)
    public void aceptarEliminacion() {
        citas.eliminar("Rosa Condori", true);
        citas.esperarMensaje("Cita eliminada");
        assertEquals(BaseDatos.citas().size(), 0);
    }

    @Test(groups = "excepciones", expectedExceptions = NoAlertPresentException.class)
    public void sinAlerta() {
        driver.switchTo().alert();
    }

    @Test(groups = "excepciones", expectedExceptions = TimeoutException.class)
    public void tiempoAgotado() {
        new WebDriverWait(driver, Duration.ofSeconds(2))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("noExiste")));
    }

    @Test(groups = "excepciones")
    public void elementoObsoletoYNoEncontrado() {
        WebElement fila = citas.filaDe("Rosa Condori");
        citas.eliminar("Rosa Condori", true);
        citas.esperarMensaje("Cita eliminada");
        assertThrows(StaleElementReferenceException.class, fila::getText);
        assertFalse(citas.existe(By.id("noExiste")));
    }
}
