package testcase;

import org.testng.annotations.Test;
import pageobject.*;
import testbase.BaseTest;
import utils.ConfigReades;

public class CompraProductoTest extends BaseTest {

    private HomePage homePage;
    private MenuPage menuPage;
    private LoginPage loginPage;
    private ZapatosPage zapatosPage;
    private ProductoPage productoPage;
    private CarritoPage carritoPage;
    private CheckoutPage checkoutPage;

    @Test
    public void comprarProductoExitosamente(){
        homePage = new HomePage(driver);
        menuPage = new MenuPage(driver);
        loginPage = new LoginPage(driver);
        zapatosPage = new ZapatosPage(driver);
        productoPage = new ProductoPage(driver);
        carritoPage = new CarritoPage(driver);
        checkoutPage = new CheckoutPage(driver);

        String cedula = ConfigReades.get("cedula.registrada");
        String contrasenaActual = ConfigReades.get("password.registrada");

        homePage.cerrarCookie();
        menuPage.irAMiCuenta();
        loginPage.iniciarSesion(cedula, contrasenaActual);
        menuPage.irACategoriaZapatos();
        zapatosPage.seleccionarZapatoPorPosicion(2);
        productoPage.seleccionarTalla("36");
        productoPage.agregarAlCarrito();
        menuPage.irAlCarrito();
        carritoPage.irACheckout();
        checkoutPage.continuarCompra();

    }

}
