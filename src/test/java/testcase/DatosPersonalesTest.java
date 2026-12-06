package testcase;

import io.qameta.allure.Allure;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pageobject.DatosPersonalesPage;
import pageobject.HomePage;
import pageobject.LoginPage;
import pageobject.MenuPage;
import pageobject.MiCuentaPage;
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

    // Permite restaurar la contraseña aunque falle la validación del nuevo acceso.
    private boolean contrasenaCambiada = false;

    @Test(groups = {"E2E"}, description = "Cambio de contraseña y acceso con la nueva credencial")
    public void actualizarContrasenaExitosamente() {
        contrasenaCambiada = false;
        homePage = new HomePage(driver);
        menuPage = new MenuPage(driver);
        loginPage = new LoginPage(driver);
        miCuentaPage = new MiCuentaPage(driver);
        datosPersonalesPage = new DatosPersonalesPage(driver);

        cedula = ConfigReades.get("cedula.registrada");
        contrasenaActual = ConfigReades.get("password.registrada");
        contrasenaNueva = ConfigReades.get("password.actualizada");

        Allure.step("Iniciar sesión con la contraseña actual", () -> {
            homePage.cerrarCookie();
            menuPage.irAMiCuenta();
            loginPage.iniciarSesion(cedula, contrasenaActual);
        });

        Allure.step("Cambiar la contraseña", () -> {
            miCuentaPage.irADatos();
            datosPersonalesPage.cambiarContrasena(contrasenaActual, contrasenaNueva);
            contrasenaCambiada = true;
        });

        // El cambio de contraseña redirige al login; se valida el acceso con la nueva.
        Allure.step("Validar el acceso con la contraseña nueva", () -> {
            loginPage.iniciarSesion(cedula, contrasenaNueva);
            Assert.assertTrue(miCuentaPage.esperarUrl(ConfigReades.get("url.pedidos")),
                    "No se llegó a la URL de pedidos con la contraseña nueva");
            Assert.assertTrue(miCuentaPage.estaSesionIniciada(),
                    "No se confirmó una sesión iniciada con la contraseña nueva");
        });
    }

    @AfterMethod(alwaysRun = true)
    public void restaurarContrasena() {
        if (!contrasenaCambiada) {
            return;
        }

        Allure.step("Restaurar la contraseña original y comprobar el acceso", () -> {
            // Descarta la sesión anterior para restaurar desde un acceso nuevo.
            driver.manage().deleteAllCookies();
            driver.get(ConfigReades.get("url.base"));
            homePage.cerrarCookie();
            menuPage.irAMiCuenta();
            loginPage.iniciarSesion(cedula, contrasenaNueva);
            miCuentaPage.irADatos();
            datosPersonalesPage.cambiarContrasena(contrasenaNueva, contrasenaActual);

            loginPage.iniciarSesion(cedula, contrasenaActual);
            Assert.assertTrue(miCuentaPage.esperarUrl(ConfigReades.get("url.pedidos")),
                    "No se llegó a la URL de pedidos al restaurar la contraseña original");
            Assert.assertTrue(miCuentaPage.estaSesionIniciada(),
                    "No se confirmó el acceso con la contraseña original tras restaurarla");
            contrasenaCambiada = false;
        });
    }
}
