package tests;

import clinica.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import pages.ClinicaPage;
import java.time.LocalDate;
import static org.testng.Assert.assertEquals;

public class ClinicaTest {
    private WebDriver driver;
    private ClinicaPage pagina;
    private final String futura = LocalDate.now().plusDays(30).toString();

    @BeforeClass
    public void iniciarApp() throws Exception {
        App.iniciar();
    }

    @AfterClass(alwaysRun = true)
    public void detenerApp() {
        App.detener();
    }

    @BeforeMethod
    public void abrir() {
        BaseDatos.ejecutar("DELETE FROM citas");
        driver = new ChromeDriver(); // Para Edge: new EdgeDriver()
        pagina = new ClinicaPage(driver);
        pagina.abrir();
    }

    @AfterMethod(alwaysRun = true)
    public void cerrar(org.testng.ITestResult r) {
        if (driver != null) {
            Capturas.guardar(driver, r);
            driver.quit();
        }
    }

    @DataProvider
    public Object[][] accesos() {
        return new Object[][]{
                {"admin", "1234", "Bienvenido"},
                {"admin", "0000", "Credenciales incorrectas"},
                {"otro", "1234", "Credenciales incorrectas"}};
    }

    @Test(dataProvider = "accesos")
    public void login(String usuario, String clave, String esperado) {
        assertEquals(pagina.login(usuario, clave), esperado);
    }

    @DataProvider
    public Object[][] reservas() {
        return new Object[][]{
                {"Ana Quispe", "Medicina", futura, "Cita registrada", 1},
                {"An", "Pediatria", futura, "Nombre de paciente invalido", 0},
                {"Luis Mamani", "Odontologia", "2020-01-01", "La fecha ya paso", 0}};
    }

    // Prueba de interfaz + verificacion en base de datos
    @Test(dataProvider = "reservas")
    public void reserva(String paciente, String especialidad, String fecha, String esperado, int filas) {
        pagina.login("admin", "1234");
        assertEquals(pagina.reservar(paciente, especialidad, fecha), esperado);
        assertEquals(BaseDatos.citas().size(), filas);
    }

    @Test
    public void horarioOcupado() {
        pagina.login("admin", "1234");
        pagina.reservar("Ana Quispe", "Medicina", futura);
        assertEquals(pagina.reservar("Luis Mamani", "Medicina", futura), "Horario ocupado");
        assertEquals(BaseDatos.citas().size(), 1);
    }
}
