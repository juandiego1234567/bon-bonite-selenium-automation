package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductoPage extends BasePage{

    private final By botonAgregarAlCarrito = By.xpath("//button[normalize-space(.)='Añadir al carrito']");

    public ProductoPage(WebDriver driver) {
        super(driver);
    }

    public void agregarAlCarrito() {
        hacerClic(botonAgregarAlCarrito);
    }

    public void seleccionarTalla(String talla) {
        By botonTalla = By.cssSelector("form.cart button[data-attribute_name='attribute_pa_talla']"
                + "[data-value='" + talla + "']");
        hacerScrollHastaElemento(botonTalla);
        hacerClic(botonTalla);
    }

}
