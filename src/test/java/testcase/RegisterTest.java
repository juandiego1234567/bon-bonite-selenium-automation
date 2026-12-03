package testcase;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageobject.HomePage;
import pageobject.LoginPage;
import pageobject.MenuPage;
import pageobject.MiCuentaPage;
import pageobject.RegisterPage;
import testbase.BaseTest;
import utils.ConfigReades;
import utils.DataGenerator;

public class RegisterTest extends BaseTest {
    private HomePage homePage;
    private MenuPage menuPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;
    private MiCuentaPage miCuentaPage;

    @Test(groups = {"E2E"}, description = "Registro exitoso de un usuario nuevo")
    public void registrarUsuarioExitosamente() {
        homePage = new HomePage(driver);
        menuPage = new MenuPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        miCuentaPage = new MiCuentaPage(driver);

        String cedula = DataGenerator.generarCedula();
        String nombres = DataGenerator.generarNombre();
        String apellidos = DataGenerator.generarApellido();
        String correo = DataGenerator.generarCorreo();
        String contrasena = DataGenerator.generarContrasena();

        homePage.cerrarCookie();
        menuPage.irAMiCuenta();
        loginPage.irACrearCuenta();
        registerPage.registrarUsuario(cedula, nombres, apellidos, correo, contrasena);

        String urlEsperada = ConfigReades.get("url.pedidos");
        Assert.assertTrue(registerPage.esperarUrl(urlEsperada),
                "Después de registrarse no se llegó a la URL de pedidos");
        Assert.assertTrue(miCuentaPage.estaSesionIniciada(),
                "Después del registro no se confirmó una sesión iniciada");
    }
}
