package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Quotes;

import java.util.List;

public class CarritoPage extends BasePage{

    private final By botonFinalizarCompra = By.xpath("//a[normalize-space(.)='Finalizar compra']");
    private final By nombreProducto = By.cssSelector("form.woocommerce-cart-form .product-name a");
    private final By cantidadProducto = By.xpath("(//input[starts-with(@id, 'quantity_')])[2]");
    private final By mensajeCarritoVacio = By.xpath("//h1[contains(text(), 'está vacío')]");

    public CarritoPage(WebDriver driver) {
        super(driver);
    }

    public void irACheckout(){
        hacerClic(botonFinalizarCompra);
    }

    public String obtenerNombreProducto() {
        return obtenerTextoVisible(nombreProducto);
    }

    public String obtenerCantidadProducto() {
        return esperarElementoVisible(cantidadProducto).getDomProperty("value");
    }

    public void eliminarProducto(String nombreConTalla) {
        By botonEliminarProducto = By.xpath("//tr[.//a[normalize-space()=" + Quotes.escape(nombreConTalla) + "]]//a[@class='remove']");

        // Espera a saber si el carrito esta vacio o tiene un producto para eliminar.
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(mensajeCarritoVacio),
                ExpectedConditions.elementToBeClickable(botonEliminarProducto)));

        List<WebElement> mensajes = driver.findElements(mensajeCarritoVacio);
        if (!mensajes.isEmpty() && mensajes.get(0).isDisplayed()) {
            return;
        }

        hacerClic(botonEliminarProducto);
    }

    public String obtenerMensajeCarritoVacio() {
        return obtenerTextoVisible(mensajeCarritoVacio);
    }

}
