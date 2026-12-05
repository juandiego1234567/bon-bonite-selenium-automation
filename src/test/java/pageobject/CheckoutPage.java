package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage{

    private final By botonContinuar = By.xpath("//button[normalize-space(.)='Continuar']");
    private final By formularioFacturacion = By.id("customer_details");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void continuarCompra(){
        hacerClic(botonContinuar);
    }

    public boolean estaFormularioVisible() {
        return esperarElementoVisible(formularioFacturacion).isDisplayed();
    }

}
