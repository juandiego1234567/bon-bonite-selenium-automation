package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MenuPage extends BasePage{

    private final By botonMyAccount = By.xpath("//div[@id='toggle-account-menu']//a[@class='hover:opacity-70 transition-all']//*[name()='svg']");
    private final By menuZapatos = By.xpath("(//a[normalize-space(.)='Zapatos'])[1]");
    private final By botonCarrito = By.cssSelector("a.cart-contents");

    public MenuPage(WebDriver driver) {
        super(driver);
    }

    public void irAMiCuenta(){
        hacerClic(botonMyAccount);
    }

    public void irACategoriaZapatos(){
        hacerClic(menuZapatos);
    }

    public void irAlCarrito(){
        hacerClic(botonCarrito);
    }

}
