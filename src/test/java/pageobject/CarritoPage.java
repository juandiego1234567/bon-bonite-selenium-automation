package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CarritoPage extends BasePage{

    private final By botonFinalizarCompra = By.xpath("//a[normalize-space(.)='Finalizar compra']");

    public CarritoPage(WebDriver driver) {
        super(driver);
    }

    public void irACheckout(){
        hacerClic(botonFinalizarCompra);
    }

}
