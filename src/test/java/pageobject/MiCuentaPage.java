package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MiCuentaPage extends BasePage{

    private final By botonDatos = By.cssSelector("nav a[href$='/mi-cuenta/edit-account/']");

    public MiCuentaPage(WebDriver driver) {
        super(driver);
    }

    public void irADatos(){
        hacerClic(botonDatos);
    }

    // El enlace Datos de la cuenta solo aparece cuando hay una sesion iniciada.
    public boolean estaSesionIniciada(){
        return esperarElementoVisible(botonDatos).isDisplayed();
    }

}
