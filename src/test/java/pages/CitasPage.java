package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CitasPage extends BasePage {
    // Localizadores avanzados: CSS y XPath
    private final By turnoTarde = By.cssSelector("input[name='turno'][value='tarde']");
    private final By primeraVez = By.cssSelector("label > input#primeraVez");
    private final By paciente = By.name("paciente");
    private final By fecha = By.cssSelector("input[placeholder^='AAAA']");

    public CitasPage(WebDriver driver) {
        super(driver);
    }

    private By fila(String nombre) {
        return By.xpath("//tbody[@id='tabla']/tr[td[text()='" + nombre + "']]");
    }

    public void reservarConEnter(String nombre, String dia) {
        visible(paciente).sendKeys(nombre);
        visible(fecha).sendKeys(dia, Keys.ENTER);
    }

    public boolean marcarPrimeraVez() {
        visible(primeraVez).click();
        return driver.findElement(primeraVez).isSelected();
    }

    public boolean elegirTarde() {
        visible(turnoTarde).click();
        return driver.findElement(turnoTarde).isSelected();
    }

    public String verAyuda() {
        new Actions(driver).moveToElement(visible(By.id("ayuda"))).perform();
        return visible(By.id("tooltip")).getText();
    }

    public WebElement filaDe(String nombre) {
        return visible(fila(nombre));
    }

    /** Pulsa Eliminar y responde la alerta de confirmacion. */
    public void eliminar(String nombre, boolean aceptar) {
        filaDe(nombre).findElement(By.xpath(".//button[text()='Eliminar']")).click();
        Alert alerta = espera.until(ExpectedConditions.alertIsPresent());
        if (aceptar) alerta.accept();
        else alerta.dismiss();
    }
}
