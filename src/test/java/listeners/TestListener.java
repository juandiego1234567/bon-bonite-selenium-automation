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

// TestNG llama a estos metodos automaticamente cuando las pruebas inician, terminan o fallan.
// Reporter muestra los mensajes en la consola y los guarda en el reporte de TestNG.
public class TestListener implements ITestListener, IConfigurationListener {

    // Registra el inicio del grupo de pruebas definido en TestNG.
    @Override
    public void onStart(ITestContext contexto) {
        Reporter.log("[INICIO DE EJECUCION] " + contexto.getName(), true);
    }

    // Muestra el nombre del test que esta por ejecutarse.
    @Override
    public void onTestStart(ITestResult resultado) {
        Reporter.log("[INICIO] " + resultado.getName(), true);
    }

    // Informa que el test termino correctamente.
    @Override
    public void onTestSuccess(ITestResult resultado) {
        Reporter.log("[APROBADA] " + resultado.getName(), true);
    }

    // Si falla un test, registra el error e intenta guardar una captura.
    @Override
    public void onTestFailure(ITestResult resultado) {
        registrarFallo(resultado, "PRUEBA FALLIDA");
    }

    // Detecta fallos en la preparacion o limpieza, como @BeforeMethod y @AfterMethod.
    @Override
    public void onConfigurationFailure(ITestResult resultado) {
        registrarFallo(resultado, "CONFIGURACION FALLIDA");
    }

    // Informa que TestNG marco el test como omitido, no como aprobado o fallido.
    @Override
    public void onTestSkipped(ITestResult resultado) {
        Reporter.log("[OMITIDA] " + resultado.getName(), true);
    }

    // Al finalizar el grupo de pruebas, muestra el total de aprobadas, fallidas y omitidas.
    @Override
    public void onFinish(ITestContext contexto) {
        int pruebasAprobadas = contexto.getPassedTests().size();
        int pruebasFallidas = contexto.getFailedTests().size();
        int pruebasOmitidas = contexto.getSkippedTests().size();

        Reporter.log("[FIN DE EJECUCION] Aprobadas: " + pruebasAprobadas
                + " | Fallidas: " + pruebasFallidas
                + " | Omitidas: " + pruebasOmitidas, true);
    }

    // Los eventos de fallo llaman a este metodo para mostrar el error y solicitar la captura.
    private void registrarFallo(ITestResult resultado, String tipoFallo) {
        Reporter.log("[" + tipoFallo + "] " + resultado.getName(), true);

        Throwable errorDelTest = resultado.getThrowable();
        if (errorDelTest != null) {
            Reporter.log("[ERROR] " + errorDelTest, true);
        }

        guardarCaptura(resultado);
    }

    /**
     * Usa el navegador del test para guardar un PNG del fallo antes de que se cierre.
     * @param resultado informacion del test que TestNG entrego al listener
     */
    private void guardarCaptura(ITestResult resultado) {
        Object instanciaDelTest = resultado.getInstance();
        if (!(instanciaDelTest instanceof BaseTest pruebaBase)) {
            Reporter.log("[CAPTURA NO DISPONIBLE] La prueba no hereda de BaseTest.", true);
            return;
        }

        WebDriver driver = pruebaBase.getDriver();
        if (!(driver instanceof TakesScreenshot capturador)) {
            Reporter.log("[CAPTURA NO DISPONIBLE] No hay un navegador activo que permita capturas.", true);
            return;
        }

        try {
            byte[] imagenPng = capturador.getScreenshotAs(OutputType.BYTES);

            Path carpetaCapturas = Path.of("screenshots").toAbsolutePath();
            Files.createDirectories(carpetaCapturas);

            String nombreClase = pruebaBase.getClass().getSimpleName();
            String nombreTest = resultado.getName();
            String nombreBase = nombreClase + "_" + nombreTest;
            // Evita caracteres invalidos en Windows y nombres repetidos entre ejecuciones.
            String nombreSeguro = nombreBase.replaceAll("[^a-zA-Z0-9_-]", "_");
            String identificadorUnico = UUID.randomUUID().toString();
            String nombreArchivo = nombreSeguro + "_" + identificadorUnico + ".png";

            Path rutaCaptura = carpetaCapturas.resolve(nombreArchivo);
            Files.write(rutaCaptura, imagenPng, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);

            resultado.setAttribute("captura", rutaCaptura.toString());
            Reporter.log("[CAPTURA GUARDADA] " + rutaCaptura, true);
        } catch (IOException | WebDriverException errorCaptura) {
            Reporter.log("[ERROR DE CAPTURA] " + resultado.getName() + ": " + errorCaptura, true);
            errorCaptura.printStackTrace(System.err);
        }
    }
}
