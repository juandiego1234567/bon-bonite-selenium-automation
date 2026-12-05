package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CarritoPage extends BasePage{

    private final By botonFinalizarCompra = By.xpath("//a[normalize-space(.)='Finalizar compra']");
    private final By nombreProducto = By.cssSelector("form.woocommerce-cart-form .product-name a");
    private final By cantidadProducto = By.xpath("(//input[starts-with(@id, 'quantity_')])[2]");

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

}
