package tests;

import org.openqa.selenium.*;
import org.testng.*;
import java.nio.file.*;

/** Guarda una captura cuando una prueba falla. */
public class Capturas implements ITestListener {
    @Override
    public void onTestFailure(ITestResult r) {
        if (r.getInstance() instanceof AvanzadoTest t && t.driver != null) {
            try {
                Files.createDirectories(Path.of("capturas"));
                Files.copy(((TakesScreenshot) t.driver).getScreenshotAs(OutputType.FILE).toPath(),
                        Path.of("capturas", r.getName() + ".png"), StandardCopyOption.REPLACE_EXISTING);
            } catch (Exception e) {
                System.out.println("No se pudo capturar: " + e.getMessage());
            }
        }
    }
}
