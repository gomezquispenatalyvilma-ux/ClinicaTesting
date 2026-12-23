package tests;

import clinica.App;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import pages.GuiasPage;
import static org.testng.Assert.*;

public class GuiasTest {
    private WebDriver driver;
    private GuiasPage pagina;

    @BeforeClass
    public void iniciar() throws Exception { App.iniciar(); }

    @AfterClass(alwaysRun = true)
    public void detener() { App.detener(); }

    @BeforeMethod(alwaysRun = true)
    public void abrir() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        pagina = new GuiasPage(driver);
        pagina.abrir();
    }

    @AfterMethod(alwaysRun = true)
    public void cerrar() {
        if (driver != null) driver.quit();
    }

    @Test(description = "Localizadores relativos y XPath avanzado")
    public void localizadores() {
        assertTrue(pagina.tituloArriba().contains("San Rom"));
        assertEquals(pagina.idDelHermano(), "clave");
        pagina.entrarConRelativos();
        pagina.esperarMensaje("Bienvenido");
    }

    @Test(description = "ElementNotInteractableException")
    public void elementoOculto() { assertTrue(pagina.campoOculto()); }

    @Test(description = "ElementClickInterceptedException con finally")
    public void clicTapado() {
        assertTrue(pagina.botonTapado());
        pagina.ingresar();
        pagina.esperarMensaje("Credenciales incorrectas");
    }

    @Test(description = "NoSuchFrameException y cambio de frame")
    public void frames() {
        assertTrue(pagina.frameInexistente());
        assertEquals(pagina.leerDentroDelFrame(), "Ayuda");
    }

    @Test(description = "InvalidSelectorException")
    public void selectorInvalido() { assertTrue(pagina.xpathMalEscrito()); }
}
