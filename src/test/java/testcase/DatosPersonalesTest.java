package testcase;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pageobject.*;
import testbase.BaseTest;
import utils.ConfigReades;

public class DatosPersonalesTest extends BaseTest {

    // Atributos de la clase: así el @AfterMethod también puede usarlos
    private HomePage homePage;
    private MenuPage menuPage;
    private LoginPage loginPage;
    private MiCuentaPage miCuentaPage;
    private DatosPersonalesPage datosPersonalesPage;

    private String cedula;
    private String contrasenaActual;
    private String contrasenaNueva;

    // Pasa a true solo cuando el test llegó a cambiar la contraseña
    private boolean contrasenaCambiada = false;

    @Test
    public void actualizarContrasenaExitosamente(){
        homePage = new HomePage(driver);
        menuPage = new MenuPage(driver);
        loginPage = new LoginPage(driver);
        miCuentaPage = new MiCuentaPage(driver);
        datosPersonalesPage = new DatosPersonalesPage(driver);

        cedula = ConfigReades.get("cedula.registrada");
        contrasenaActual = ConfigReades.get("password.registrada");
        contrasenaNueva = ConfigReades.get("password.actualizada");

        // PASO 1: iniciar sesión con la contraseña actual
        homePage.cerrarCookie();
        menuPage.irAMiCuenta();
        loginPage.iniciarSesion(cedula, contrasenaActual);

        // PASO 2 y 3: ir a Datos y cambiar la contraseña
        miCuentaPage.irADatos();
        datosPersonalesPage.cambiarContrasena(contrasenaActual, contrasenaNueva);

        // PASO 4: el sitio redirige al login; entrar con la contraseña nueva y validar
        loginPage.iniciarSesion(cedula, contrasenaNueva);
        Assert.assertTrue(miCuentaPage.esperarUrl(ConfigReades.get("url.pedidos")),"No se pudo iniciar sesión con la contraseña nueva");
        contrasenaCambiada = true;
    }

    @AfterMethod(alwaysRun = true)
    public void restaurarContrasena() {
        if (contrasenaCambiada) {
            try {
                // Parte siempre desde cero: borra la sesión que pudo quedar abierta
                driver.manage().deleteAllCookies();
                driver.get(ConfigReades.get("url.base"));

                // Entra con la contraseña nueva y vuelve a poner la original
                homePage.cerrarCookie();
                menuPage.irAMiCuenta();
                loginPage.iniciarSesion(cedula, contrasenaNueva);
                miCuentaPage.irADatos();
                datosPersonalesPage.cambiarContrasena(contrasenaNueva, contrasenaActual);
            } catch (Exception e) {
                System.out.println("No se pudo restaurar la contraseña: " + e.getMessage());
            }
        }
    }

}
