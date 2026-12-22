package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class ClinicaPage {
    private final WebDriver driver;
    private final WebDriverWait espera;

    public ClinicaPage(WebDriver driver) {
        this.driver = driver;
        this.espera = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void abrir() {
        driver.get("http://localhost:8090");
    }

    private void escribir(String id, String texto) {
        WebElement e = driver.findElement(By.id(id));
        e.clear();
        e.sendKeys(texto);
        pausa();
    }

    public String login(String usuario, String clave) {
        escribir("usuario", usuario);
        escribir("clave", clave);
        driver.findElement(By.id("btnLogin")).click();
        return mensaje();
    }

    public String reservar(String paciente, String especialidad, String fecha) {
        escribir("paciente", paciente);
        new Select(driver.findElement(By.id("especialidad"))).selectByVisibleText(especialidad);
        escribir("fecha", fecha);
        driver.findElement(By.id("btnReservar")).click();
        String texto = mensaje();
        pausa();
        pausa();
        pausa();
        return texto;
    }

    private String mensaje() {
        return espera.until(d -> {
            String t = d.findElement(By.id("msg")).getText();
            return t.isEmpty() ? null : t;
        });
    }
    private void pausa() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
