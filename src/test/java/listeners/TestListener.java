package listeners;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.testng.IConfigurationListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import testbase.BaseTest;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.UUID;

// Registra los eventos en consola y en el reporte de TestNG.
public class TestListener implements ITestListener, IConfigurationListener {

    @Override
    public void onStart(ITestContext contexto) {
        Reporter.log("[INICIO DE EJECUCION] " + contexto.getName(), true);
    }

    @Override
    public void onTestStart(ITestResult resultado) {
        Reporter.log("[INICIO] " + resultado.getName(), true);
    }

    @Override
    public void onTestSuccess(ITestResult resultado) {
        Reporter.log("[APROBADA] " + resultado.getName(), true);
    }

    @Override
    public void onTestFailure(ITestResult resultado) {
        registrarFallo(resultado, "PRUEBA FALLIDA");
    }

    @Override
    public void onConfigurationFailure(ITestResult resultado) {
        registrarFallo(resultado, "CONFIGURACION FALLIDA");
    }

    @Override
    public void onTestSkipped(ITestResult resultado) {
        Reporter.log("[OMITIDA] " + resultado.getName(), true);
    }

    @Override
    public void onFinish(ITestContext contexto) {
        Reporter.log("[FIN DE EJECUCION] Aprobadas: " + contexto.getPassedTests().size()
                + " | Fallidas: " + contexto.getFailedTests().size()
                + " | Omitidas: " + contexto.getSkippedTests().size(), true);
    }

    private void registrarFallo(ITestResult resultado, String evento) {
        Reporter.log("[" + evento + "] " + resultado.getName(), true);
        if (resultado.getThrowable() != null) {
            Reporter.log("[ERROR] " + resultado.getThrowable(), true);
        }
        // guardarCaptura(resultado);
    }

    /** Guarda la captura antes de que BaseTest cierre el navegador.
    private void guardarCaptura(ITestResult resultado) {
        if (!(resultado.getInstance() instanceof BaseTest prueba)) {
            Reporter.log("[CAPTURA NO DISPONIBLE] La prueba no hereda de BaseTest.", true);
            return;
        }

        WebDriver driver = prueba.getDriver();
        if (!(driver instanceof TakesScreenshot navegador)) {
            Reporter.log("[CAPTURA NO DISPONIBLE] No hay un navegador activo que permita capturas.", true);
            return;
        }

        try {
            byte[] imagen = navegador.getScreenshotAs(OutputType.BYTES);
            Path carpeta = Path.of("screenshots").toAbsolutePath();
            Files.createDirectories(carpeta);

            String nombre = prueba.getClass().getSimpleName() + "_" + resultado.getName();
            nombre = nombre.replaceAll("[^a-zA-Z0-9_-]", "_");
            Path captura = carpeta.resolve(nombre + "_" + UUID.randomUUID() + ".png");
            Files.write(captura, imagen, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);

            resultado.setAttribute("captura", captura.toString());
            Reporter.log("[CAPTURA GUARDADA] " + captura, true);
        } catch (IOException | WebDriverException e) {
            Reporter.log("[ERROR DE CAPTURA] " + resultado.getName() + ": " + e, true);
            e.printStackTrace(System.err);
        }

        try {
            Reporter.log("[URL DEL FALLO] " + driver.getCurrentUrl(), true);
        } catch (WebDriverException e) {
            Reporter.log("[ERROR AL CONSULTAR URL] " + e, true);
            e.printStackTrace(System.err);
        }
    }
     **/

}
