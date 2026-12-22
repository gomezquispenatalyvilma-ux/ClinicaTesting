package tests;

import org.openqa.selenium.*;
import org.testng.*;
import java.nio.file.*;

/** Guarda una captura al terminar cada prueba. */
public class Capturas implements ITestListener {
    private static int numero = 0;

    public static void guardar(WebDriver driver, ITestResult r) {
        try {
            Files.createDirectories(Path.of("capturas"));
            Files.copy(((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath(),
                    Path.of("capturas", r.getName() + "_" + (++numero) + ".png"),
                    StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            System.out.println("No se pudo capturar: " + e.getMessage());
        }
    }
}