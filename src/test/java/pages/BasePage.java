package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait espera;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.espera = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement visible(By localizador) {
        return espera.until(ExpectedConditions.visibilityOfElementLocated(localizador));
    }

    /** Manejo de excepciones: responde false en vez de fallar. */
    public boolean existe(By localizador) {
        try {
            driver.findElement(localizador);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /** Espera fluida: revisa cada 200 ms. */
    public String esperarMensaje(String esperado) {
        new FluentWait<>(driver).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofMillis(200))
                .ignoring(NoSuchElementException.class)
                .until(d -> d.findElement(By.id("msg")).getText().equals(esperado));
        return esperado;
    }
}
