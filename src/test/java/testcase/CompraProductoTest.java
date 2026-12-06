package testcase;

import io.qameta.allure.Allure;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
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

    // Datos compartidos entre la prueba y la limpieza.
    private String nombreProducto;
    private String talla;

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
        String identificadorProducto = ConfigReades.get("producto.identificador");
        nombreProducto = ConfigReades.get("producto.nombre");
        talla = ConfigReades.get("producto.talla");

        Allure.step("Iniciar sesión", () -> {
            homePage.cerrarCookie();
            menuPage.irAMiCuenta();
            loginPage.iniciarSesion(cedula, contrasenaActual);
        });

        Allure.step("Seleccionar producto y talla y añadir al carrito", () -> {
            menuPage.irACategoriaZapatos();
            zapatosPage.seleccionarZapato(identificadorProducto);
            productoPage.seleccionarTalla(talla);
            productoPage.agregarAlCarrito();
        });

        Allure.step("Validar producto, talla y cantidad en el carrito", () -> {
            menuPage.irAlCarrito();
            Assert.assertEquals(carritoPage.obtenerNombreProducto(),
                    nombreProducto + " - " + talla,
                    "El producto o la talla del carrito no coinciden");
            Assert.assertEquals(carritoPage.obtenerCantidadProducto(), "1",
                    "El carrito debe contener una unidad del producto");
        });

        Allure.step("Llegar al checkout y comprobar el formulario", () -> {
            carritoPage.irACheckout();
            checkoutPage.continuarCompra();
            Assert.assertTrue(checkoutPage.estaFormularioVisible(),
                    "No se muestra el formulario de facturación del checkout");
        });
    }

    // Se ejecuta incluso si falla la prueba, para evitar que queden productos en futuras ejecuciones.
    // Retira el producto configurado y comprueba que el carrito quede vacío usando la misma sesión.
    @AfterMethod(alwaysRun = true)
    public void limpiarCarrito(){
        if (driver == null || menuPage == null || carritoPage == null || nombreProducto == null || talla == null) {
            logger.info("Se omite la limpieza: el navegador, las paginas o los datos del producto no se inicializaron.");
            return;
        }

        String mensajeEsperado = ConfigReades.get("carrito.mensaje.vacio");

        Allure.step("Limpiar el carrito y comprobar que quedó vacío", () -> {
            menuPage.irAlCarrito();
            carritoPage.eliminarProducto(nombreProducto + " - " + talla);
            Assert.assertEquals(carritoPage.obtenerMensajeCarritoVacio(), mensajeEsperado,
                    "El carrito no quedó vacío después de eliminar el producto");
        });
    }
}
