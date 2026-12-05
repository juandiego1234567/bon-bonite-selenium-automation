package testcase;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageobject.CarritoPage;
import pageobject.CheckoutPage;
import pageobject.HomePage;
import pageobject.LoginPage;
import pageobject.MenuPage;
import pageobject.ProductoPage;
import pageobject.ZapatosPage;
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

    @Test(groups = {"E2E"}, description = "Flujo de compra hasta el checkout, sin realizar el pedido")
    public void comprarProductoHastaCheckoutExitosamente() {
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
        zapatosPage.seleccionarZapato("zapato-en-gamuza-tabaco");
        productoPage.seleccionarTalla("36");
        productoPage.agregarAlCarrito();
        menuPage.irAlCarrito();

        Assert.assertEquals(carritoPage.obtenerNombreProducto(),
                "Zapato en gamuza tabaco - 36",
                "El producto o la talla del carrito no coinciden");
        Assert.assertEquals(carritoPage.obtenerCantidadProducto(), "1",
                "El carrito debe contener una unidad del producto");

        carritoPage.irACheckout();
        checkoutPage.continuarCompra();

        Assert.assertTrue(checkoutPage.estaFormularioVisible(),
                "No se muestra el formulario de facturación del checkout");
    }
}
