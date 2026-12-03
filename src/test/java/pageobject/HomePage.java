package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{

    private final By botonCerrarCokie = By.xpath("//div[@id='cookiescript_reject']");


    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void cerrarCookie(){
        cerrarCookiesSiAparece(botonCerrarCokie);
    }

}
