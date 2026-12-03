package testbase;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReades;

public class BaseTest {

    // Driver compartido con las clases hijas (protected).
    protected WebDriver driver;

    // Devuelve el navegador para que el listener pueda tomar capturas de los fallos.
    public WebDriver getDriver() {
        return driver;
    }

    // Inicializa el registro de mensajes de la clase actual utilizando la configuración de log4j2.xml.
    protected Logger logger = LogManager.getLogger(this.getClass());

    // Se ejecuta ANTES de cada método Test.
    // Abre el navegador configurado, lo maximiza y navega a la URL base.
    @BeforeMethod
    public void setup() {
        String navegador = ConfigReades.get("nombre.navegador");

        logger.info("Abriendo el navegador '{}'.", navegador);

        if (navegador.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (navegador.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else if (navegador.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else {
            logger.error("El navegador '{}' no es compatible. Revisa la propiedad 'nombre.navegador'.", navegador);
            throw new RuntimeException("Error: El navegador especificado no es compatible.");
        }

        driver.manage().window().maximize();
        driver.get(ConfigReades.get("url.base"));
    }

    // Se ejecuta incluso si falla la preparacion o la prueba.
    // Cierra el navegador y libera los recursos.
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            logger.info("Cerrando el navegador.");
            driver.quit();
        }
    }
}
