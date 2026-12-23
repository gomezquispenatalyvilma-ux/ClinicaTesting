package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import static org.openqa.selenium.support.locators.RelativeLocator.with;

/** Guia 10 (localizadores) y Guia 12 (excepciones). */
public class GuiasPage extends BasePage {
    private final By usuario = By.id("usuario");
    private final By clave = By.id("clave");
    private final By botonIngresar = By.xpath("//button[contains(text(),'Ingresar')]");

    public GuiasPage(WebDriver driver) { super(driver); }

    public void abrir() { driver.get("http://localhost:8090"); }

    private void js(String codigo) { ((JavascriptExecutor) driver).executeScript(codigo); }

    // Localizadores relativos: "el que esta a la derecha de..."
    public void entrarConRelativos() {
        driver.findElement(usuario).sendKeys("admin");
        driver.findElement(with(By.tagName("input")).toRightOf(usuario)).sendKeys("1234");
        driver.findElement(with(By.tagName("button")).toRightOf(clave)).click();
    }

    public String tituloArriba() {
        return driver.findElement(with(By.tagName("h1")).above(usuario)).getText();
    }

    // XPath avanzado: eje following-sibling
    public String idDelHermano() {
        return driver.findElement(By.xpath("//input[@id='usuario']/following-sibling::input[1]"))
                .getAttribute("id");
    }

    public boolean campoOculto() {
        js("var i=document.createElement('input');i.id='oculto';i.style.display='none';document.body.append(i)");
        try {
            driver.findElement(By.id("oculto")).sendKeys("x");
            return false;
        } catch (ElementNotInteractableException e) {
            return true;
        }
    }

    public boolean botonTapado() {
        js("var d=document.createElement('div');d.id='tapa';d.style.cssText='position:fixed;inset:0;z-index:9';document.body.append(d)");
        try {
            driver.findElement(botonIngresar).click();
            return false;
        } catch (ElementClickInterceptedException e) {
            return true;
        } finally {
            js("document.getElementById('tapa').remove()"); // siempre se ejecuta
        }
    }

    public void ingresar() { driver.findElement(botonIngresar).click(); }

    public boolean frameInexistente() {
        try {
            driver.switchTo().frame("noExiste");
            return false;
        } catch (NoSuchFrameException e) {
            return true;
        }
    }

    public String leerDentroDelFrame() {
        js("var f=document.createElement('iframe');f.name='marco';f.srcdoc='<p id=dentro>Ayuda</p>';document.body.append(f)");
        espera.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("marco"));
        String texto = visible(By.id("dentro")).getText();
        driver.switchTo().defaultContent();
        return texto;
    }

    public boolean xpathMalEscrito() {
        try {
            driver.findElement(By.xpath("//input[@id='usuario'"));
            return false;
        } catch (InvalidSelectorException e) {
            return true;
        }
    }
}
