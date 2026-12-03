package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{

    private final By botonRegistro = By.xpath("//span[@id='show_register']");
    private final By campoCedula = By.xpath("//input[@id='username']");
    private final By campoPassword = By.xpath("//input[@id='password']");
    private final By botonIniciarSeion = By.xpath("//button[text()='Iniciar Sesión']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void irACrearCuenta(){
        hacerClic(botonRegistro);
    }

    public void iniciarSesion(String cedula, String password){
        escribirTexto(campoCedula, cedula);
        escribirTexto(campoPassword, password);
        hacerClic(botonIniciarSeion);
    }

}
