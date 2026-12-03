package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MiCuentaPage extends BasePage{

    private final By botonDatos = By.xpath("//ul[contains(@class,'[scrollbar-width:none] [&::-webkit-scrollbar]:hidden')]//a[contains(@class,'')][normalize-space()='Datos']");

    public MiCuentaPage(WebDriver driver) {
        super(driver);
    }

    public void irADatos(){
        hacerClic(botonDatos);
    }


}
