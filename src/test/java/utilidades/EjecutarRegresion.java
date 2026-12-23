package utilidades;

import org.testng.TestNG;
import java.util.List;

/** Ejecuta todo y genera el reporte HTML en la carpeta test-output. */
public class EjecutarRegresion {
    public static void main(String[] args) {
        TestNG testng = new TestNG();
        testng.setTestSuites(List.of("testng.xml"));
        testng.run();
    }
}
