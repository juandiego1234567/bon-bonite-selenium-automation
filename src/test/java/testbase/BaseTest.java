package testbase;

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

    public WebDriver getDriver(){
        return driver;
    }

    // Se ejecuta ANTES de cada método Test.
    // Abre el navegador configurado, lo maximiza y navega a la URL base.
    @BeforeMethod
    public void setup(){

        String navegador = ConfigReades.get("nombre.navegador");

        if (navegador.equalsIgnoreCase("chrome")){
            driver = new ChromeDriver();
        } else if (navegador.equalsIgnoreCase("edge")){
            driver = new EdgeDriver();
        } else if (navegador.equalsIgnoreCase("firefox")){
            driver = new  FirefoxDriver();
        }else {
            throw new RuntimeException("Error: El navegador especificado no es compatible.");
        }

        driver.manage().window().maximize();
        driver.get(ConfigReades.get("url.base"));

    }

    // Se ejecuta DESPUÉS de cada método Test (pase o falle).
    // Cierra el navegador y libera los recursos.
    @AfterMethod
    public void tearDow(){
        if (driver != null){
            driver.quit();
        }
    }

}


